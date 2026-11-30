package com.example.fitplan;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** Adds the bundled workout history once, on the demo installation's first launch. */
final class RecordingData {
    private static final String ID = "fitplan-recording-2026-sep-nov";
    private static final String MARKER = "recording_dataset";

    private RecordingData() {}

    static void install(Context context, Store store) {
        if (store.first(MARKER) != null) return;
        try (InputStream input = context.getAssets().open("recording/records.json");
                ByteArrayOutputStream text = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[16 * 1024];
            int count;
            while ((count = input.read(buffer)) != -1) text.write(buffer, 0, count);
            JSONObject data =
                    new JSONObject(new String(text.toByteArray(), StandardCharsets.UTF_8));
            store.installRecordingData(MARKER, ID, data.getJSONArray("history"));
        } catch (IOException | JSONException | SQLiteException error) {
            Log.e("FitPlanRecording", "Could not install bundled demo records.", error);
        }
    }
}
