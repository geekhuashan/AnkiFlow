# AnkiFlow

AnkiFlow 是一个兼容 Anki 生态的 Android 学习客户端。项目基于开源的
[AnkiDroid](https://github.com/ankidroid/Anki-Android) 开发，重新设计学习流程和界面，目标是让复习、添加卡片和管理牌组更连贯。

## 当前方向

- 以 Android 客户端为当前开发重点
- 使用 AnkiFlow 的视觉语言和 Material 3 组件
- 将首页设计成 Today 学习工作区，直接呈现今日待学习内容
- 将 Reviewer 设计成专注的学习工作区，提供当前牌组、当前卡片和学习工具入口
- 保持 Anki 卡片、牌组、调度和同步生态的兼容性
- iOS 客户端将在 Android 交互稳定后单独规划

## 当前状态

项目处于开发中。当前版本已经包含以下界面改造和入口。

- Today 首页和今日新卡、学习中、复习数量
- 从 Today 首页直接开始复习或添加卡片
- Reviewer 顶部的返回牌组、编辑卡片、添加卡片和浏览当前牌组入口
- Reviewer 学习工具面板
- AnkiFlow 品牌名称、颜色主题和牌组列表视觉样式
- 中文（简体）界面资源

学习算法、Anki 数据模型、牌组调度和 AnkiWeb 相关能力继续沿用 AnkiDroid 的实现。部分新交互仍需要在 Android 设备上继续验收和细化。

## 构建

需要 Android Studio、Android SDK 和项目要求的 JDK。构建 arm64-v8a release APK 可以使用：

```bash
./gradlew :AnkiDroid:assembleFullRelease \
  -PabiFilter=arm64-v8a \
  -x :AnkiDroid:lintVitalFullRelease \
  --no-daemon
```

生成的 APK 位于：

```text
AnkiDroid/build/outputs/apk/full/release/AnkiDroid-full-arm64-v8a-release.apk
```

## 下载 APK

可以直接下载当前 `main` 构建的 Android release APK。该版本只包含 arm64-v8a ABI，并启用 R8 压缩，文件大小约为 40 MB。

[下载 AnkiFlow Android APK（arm64-v8a release）](artifacts/AnkiFlow-full-arm64-v8a-release.apk)

该 APK 使用 `:AnkiDroid:assembleFullRelease -PabiFilter=arm64-v8a` 生成，适用于 arm64-v8a Android 设备。SHA-256 校验值保存在
[AnkiFlow-full-arm64-v8a-release.apk.sha256](artifacts/AnkiFlow-full-arm64-v8a-release.apk.sha256)。

release 构建使用项目现有的 fallback release keystore 签名。当前构建跳过了 `lintVitalFullRelease`，因为仓库已有的 AnkiFlow 资源检查会把未使用资源和重复英文文案作为 fatal error，APK 压缩、打包和 v2 签名验证已完成。

## 项目关系和许可证

AnkiFlow 是 AnkiDroid 的独立开发 fork，不代表 AnkiDroid 官方项目，也没有改变 AnkiDroid 的上游归属。

- AnkiDroid 主体使用 [GPL-3.0-or-later](COPYING)
- 部分后端代码使用 [AGPL-3.0](https://github.com/ankitects/anki/blob/main/LICENSE)
- AnkiDroid API 使用 [LGPL-3.0](api/COPYING.LESSER)
- 上游项目地址是 [ankidroid/Anki-Android](https://github.com/ankidroid/Anki-Android)

请在分发构建版本时同时遵守适用于对应代码和资源的许可证要求，并保留原作者和上游项目归属信息。

## 开发说明

这是一个个人开发中的公开项目。界面和交互会持续迭代，当前阶段优先验证 Android 上的学习路径、牌组操作和 Anki 数据兼容性。
