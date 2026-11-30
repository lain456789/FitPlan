package com.example.fitplan;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/** Preloads the bundled recording data into the separate demo installation on its first launch. */
final class RecordingData {
    private static final String ID = "fitplan-recording-2026-sep-nov";
    private static final String MARKER = "recording_dataset";
    private static final String DIRECTORY = "recording/";

    private RecordingData() {}

    static void install(Context context, Store store) {
        if (store.first(MARKER) != null) return;
        try {
            JSONObject data;
            try (InputStream input = context.getAssets().open(DIRECTORY + "records.json");
                    ByteArrayOutputStream text = new ByteArrayOutputStream()) {
                copy(input, text);
                data = new JSONObject(new String(text.toByteArray(), StandardCharsets.UTF_8));
            }
            JSONArray custom = data.getJSONArray("exercises");
            for (int i = 0; i < custom.length(); i++) {
                JSONObject exercise = custom.getJSONObject(i);
                CustomMedia files = new CustomMedia(context, exercise.getString("id"));
                boolean animated = exercise.getBoolean("animated");
                installAsset(context, files.thumb);
                installAsset(context, animated ? files.gif : files.photo);
            }
            store.installRecordingData(MARKER, ID, custom, data.getJSONArray("history"));
        } catch (IOException | JSONException | android.database.sqlite.SQLiteException error) {
            Log.e("FitPlanRecording", "Could not install bundled demo records.", error);
        }
    }

    private static void installAsset(Context context, File file) throws IOException {
        File dir = file.getParentFile();
        if (!dir.isDirectory() && !dir.mkdirs())
            throw new IOException("Cannot create media folder");
        File pending = File.createTempFile("recording-", ".tmp", dir);
        try {
            try (InputStream input = context.getAssets().open(DIRECTORY + file.getName());
                    OutputStream output = new FileOutputStream(pending)) {
                copy(input, output);
            }
            if (!pending.renameTo(file)) throw new IOException("Cannot install " + file.getName());
        } finally {
            pending.delete();
        }
    }

    private static void copy(InputStream input, OutputStream output) throws IOException {
        byte[] buffer = new byte[16 * 1024];
        int count;
        while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
    }
}
