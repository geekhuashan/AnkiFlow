# AnkiFlow

AnkiFlow 是一个兼容 Anki 生态的 Android 学习客户端，重点是把复习、添加卡片和管理牌组组织成更连贯的学习流程。

## 产品方向

- 以 Android 客户端为当前开发重点
- 使用 AnkiFlow 的纸面阅读感和 Material 3 组件
- 将首页设计成 Today 学习工作区，直接呈现今日待学习内容
- 将 Reviewer 设计成专注的学习工作区，提供当前牌组、当前卡片和学习工具入口
- 保持卡片、牌组、调度和同步生态的兼容性
- Android 交互稳定后，再单独规划 iOS 客户端

## 当前状态

项目处于开发中。当前版本已经包含以下界面改造和入口。

- Today 首页和今日新卡、学习中、复习数量
- 从 Today 首页直接开始复习或添加卡片
- Reviewer 顶部的返回牌组、编辑卡片、添加卡片和浏览当前牌组入口
- Reviewer 学习工具面板
- AnkiFlow 品牌名称、颜色主题和牌组列表视觉样式
- 中文（简体）界面资源

学习算法、卡片数据模型、牌组调度和同步能力继续沿用现有实现。部分新交互仍需要在 Android 设备上继续验收和细化。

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

当前公开测试版为 `beta-0.1.8`，应用内版本号为 `2.26.0beta8`。本版统一了底部 4 个标签页（Today / Browse / Stats / Settings）的视觉语言：Browse 去掉汉堡图标并统一为白底描边搜索框与圆角筛选胶囊、Stats 增加大标题与圆角白底统计容器卡片、More/Settings 升级为圆角分组卡片。该版本只包含 arm64-v8a ABI，并启用 R8 压缩，文件大小约为 40 MB。

[下载 AnkiFlow Android APK（arm64-v8a release）](artifacts/AnkiFlow-full-arm64-v8a-release.apk)

[打开 AnkiFlow beta-0.1.8 Release](https://github.com/geekhuashan/AnkiFlow/releases/tag/beta-0.1.8)

该 APK 使用项目现有的 fallback release keystore 签名。当前构建跳过了 `lintVitalFullRelease`，因为资源检查会把未使用资源和重复英文文案作为 fatal error，APK 压缩、打包和 v2 签名验证已完成。

SHA-256 校验值保存在 [AnkiFlow-full-arm64-v8a-release.apk.sha256](artifacts/AnkiFlow-full-arm64-v8a-release.apk.sha256)。

## 许可证

本仓库保留原始开源代码的版权和许可证声明。应用主体使用 GPL-3.0-or-later，部分后端组件使用 AGPL-3.0，API 模块使用 LGPL-3.0。分发构建版本时，请同时遵守 `COPYING`、`api/COPYING.LESSER` 以及各文件头部的许可要求，并保留相应的版权信息。

## 致谢

感谢 Anki 生态、原始开源项目及所有贡献者提供的基础能力和长期维护，让 AnkiFlow 可以在兼容现有学习资料的基础上继续探索新的学习界面。

这是一个个人开发中的公开项目。界面和交互会持续迭代，当前阶段优先验证 Android 上的学习路径、牌组操作和数据兼容性。
