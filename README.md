# FitPlan

FitPlan 是 CSI301 课程项目，也是一个使用 Java 和 SQLite 实现的 Android 训练记录应用。你可以按当天的时间、器械和身体状态安排训练，逐组记录实际表现，再用历史记录和图表回顾进度。训练、记录、统计和规则建议均可离线使用，界面支持简体中文和英文。

## 下载 v0.0.1

| 安装包 | 适用场景 |
| --- | --- |
| [普通版 APK](downloads/FitPlan-v0.0.1-debug.apk?raw=true) | 从自己的第一条记录开始，适合体验完整的训练流程。 |
| [演示版 APK](downloads/FitPlan-v0.0.1-demo.apk?raw=true) | 首次启动自动导入 60 条演示训练记录，适合查看历史、周报和表现分析。 |

需要 Android 7.0（API 24）或更高版本。普通版和演示版使用独立的应用 ID，可在同一台设备上安装。两个 APK 都是供课程演示和测试的调试构建。覆盖安装同一应用 ID 的旧版时，Android 要求签名一致。下载后可对照 [SHA-256 校验值](downloads/SHA256SUMS)。

## 快速开始

1. **安排训练。** 前往「训练 → 今日计划」，选择训练部位，填写可用时间、期望训练量及睡眠、饮食、酸痛情况，生成并调整计划。也可以在「我的计划」手动创建计划，或从已有计划和最近一次训练复制。
2. **逐组记录。** 开始训练后填写实际重量、次数和难度，并在需要时记录未完成原因。组间默认休息 120 秒，可选择 60 秒、90 秒或自定义时长。器械不可用时可查找替代动作，也可调整或跳过剩余组。已经记录的训练组会保留。
3. **回顾结果。** 在「首页」查看今日训练和每周趋势，在「记录 → 历史」按月浏览或筛选日期。进入「表现分析」选择动作，即可查看同一动作在实际重量、计划组数和目标次数相符时的可比表现。
4. **补记训练。** 在「记录」右上角选择「+ 补录」，填写日期、动作和实际组数，时长可留空。已有训练记录的日期不可新建补录，同一份草稿也只能添加每个动作一次。未填写原目标的补录仍计入训练统计。 [补录说明](docs/MANUAL_HISTORY.md)

「训练 → 动作库」支持按名称或肌群浏览。30 个内置动作配有离线图片和演示视频，自定义动作可选本机照片或 GIF。「我的」可切换语言、查看训练概况及维护个人训练档案。

## 演示版预览

启动「FitPlan 演示」后，进入「记录 → 历史」即可查看 2026 年 9 月的 20 条、10 月的 18 条和 11 月的 22 条训练记录。演示记录使用与普通版相同的历史和表现分析功能。若周报默认停在本周，可切换到有演示数据的日期。

| 启动页 | 演示版训练历史 |
| --- | --- |
| <img src="docs/screenshots/v001-welcome.png" width="260" alt="FitPlan v0.0.1 启动页"> | <img src="docs/screenshots/v001-demo-history.png" width="260" alt="演示版训练历史，九月 20 条、十月 18 条、十一月 22 条"> |

部分演示记录带有旧记录中的动作名称。这些名称和训练数值会在历史中保留，对应动作可能不在当前动作库中，也没有随包提供图片。

## 可选的 AI 教练

在「我的 → AI 教练与模型配置」选择智谱 GLM、DeepSeek、通义千问 Qwen、OpenAI 或自定义 OpenAI 兼容服务，填写自己的 API Key，再使用「测试连接」。下载的 APK 不内置 API Key，训练和记录功能无需配置模型。

训练记录和个人档案保存在设备本地。向 AI 教练提问时，App 在设备上从本地记录整理训练上下文，并把该上下文、当前问题及符合条件的近期对话发送给所选服务商。API Key 保存在设备的应用私有设置中。 [AI 教练实现与配置](docs/AI_COACH.md)

## 从源码运行

使用 Android Studio 打开仓库根目录，准备 Android SDK Platform 37 和 JDK 25。也可通过项目的 Gradle Wrapper 构建。Windows 将命令中的 `./gradlew` 换成 `gradlew.bat`。

```bash
./gradlew :app:assembleDebug :app:assembleDemo
./gradlew check
```

生成文件分别为 `app/build/outputs/apk/debug/app-debug.apk` 和 `app/build/outputs/apk/demo/app-demo.apk`。在 Android Studio 中运行演示版时，可将 `app` 的 Build Variant 设为 `demo`。连接 Android 设备或启动模拟器后，可运行 `./gradlew :app:connectedDebugAndroidTest` 执行设备测试。 [开发与代码风格](CONTRIBUTING.md)

## 版本记录

v0.0.1 是课程提交版。启动页和「我的」页面从构建配置读取版本号，Java 源码按仓库现有规范统一排版。本版沿用既有训练流程和 SQLite 数据格式，演示版保留原有 60 条记录。

[开发历史](https://github.com/lain456789/FitPlan/commits/main/) · [历史安装包](downloads/) · [提交版之前的版本说明](https://github.com/lain456789/FitPlan/blob/9449c4c13765c45ab82bde2989a5abebd733825d/README.md)
