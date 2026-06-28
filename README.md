# Lh10 Game

一个基于 Android 原生 Java 的俄罗斯方块游戏菜单示例项目。项目包含开始游戏、背景音乐开关、难度选择和退出游戏等基础交互，适合作为 Android 入门练习或课程作业参考。

## 截图

![应用截图](ScreenShot_2026-06-28_121603_953.png)

## 功能

- 显示“俄罗斯方块”游戏标题。
- 提供“开始游戏”按钮入口。
- 支持通过复选框开启或暂停背景音乐。
- 提供初级、中级、高级三个游戏难度选项。
- 提供“退出游戏”按钮关闭当前页面。
- 在页面销毁时释放 `MediaPlayer` 资源。

## 技术栈

- Android 原生应用
- Java
- Gradle Kotlin DSL
- Android Gradle Plugin 8.6.0
- compileSdk 34 / targetSdk 34 / minSdk 28
- AppCompat、Material Components、AndroidX Activity、ConstraintLayout

## 项目结构

```text
.
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── java/com/example/lh10/MainActivity.java
│   │   └── res/
│   │       ├── layout/activity_main.xml
│   │       ├── raw/five.mp3
│   │       └── values/
│   └── build.gradle.kts
├── gradle/libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── ScreenShot_2026-06-28_121603_953.png
```

## 运行方式

### 使用 Android Studio

1. 使用 Android Studio 打开项目根目录。
2. 等待 Gradle 同步完成。
3. 选择模拟器或连接 Android 设备。
4. 点击 Run 运行 `app` 模块。

### 使用命令行构建

Windows:

```powershell
.\gradlew.bat assembleDebug
```

macOS / Linux:

```bash
./gradlew assembleDebug
```

构建产物位于：

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 核心实现

- `MainActivity.java`：绑定按钮、复选框和难度单选组，处理背景音乐播放/暂停与退出页面逻辑。
- `activity_main.xml`：定义游戏标题、开始按钮、背景音乐选项、难度单选组和退出按钮。
- `five.mp3`：作为背景音乐资源，通过 `MediaPlayer` 循环播放。

## 说明

该项目当前主要实现游戏菜单页面和基础交互逻辑，正式游戏棋盘、方块移动、碰撞检测和计分等核心玩法可在后续版本中继续扩展。
