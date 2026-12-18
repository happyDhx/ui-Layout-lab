# Android 界面布局实验（实验2）

本仓库是《Android 应用开发》实验2 的完整实现，覆盖线性布局、表格布局、约束布局与 Jetpack Compose 布局。

## 实验内容

| 序号 | 任务 | 实现位置 |
| --- | --- | --- |
| 1 | 使用线性布局实现 4×4 的 `One,One ~ Four,Four` 单元格界面 | `LinearLayoutActivity` + `res/layout/activity_linear.xml` |
| 2 | 使用表格布局实现 `Hello TableLayout` 菜单表 | `TableLayoutActivity` + `res/layout/activity_table.xml` |
| 3 | 使用约束布局实现计算器界面（横向 + 纵向链） | `ConstraintLayout1Activity` + `res/layout/activity_constraint1.xml` |
| 4 | 使用约束布局实现星球订票界面 | `ConstraintLayout2Activity` + `res/layout/activity_constraint2.xml` |
| 5 | 使用 Jetpack Compose 实现课程学习任务清单 | `ComposeActivity` + `ui/TaskListScreen.kt` |

入口 `MainActivity` 提供 5 个按钮，分别进入上面的界面。

## 效果截图

| 线性布局 | 表格布局 | 约束布局·计算器 |
| --- | --- | --- |
| ![线性布局](docs/screenshots/01_linear.png) | ![表格布局](docs/screenshots/02_table.png) | ![计算器](docs/screenshots/03_calculator.png) |

| 约束布局·订票 | Compose 任务清单 |
| --- | --- |
| ![订票](docs/screenshots/04_booking.png) | ![Compose](docs/screenshots/05_compose.png) |

## 目录结构

```
experiment02/
├── app/src/main/java/com/example/layoutlab/
│   ├── MainActivity.kt
│   ├── LinearLayoutActivity.kt
│   ├── TableLayoutActivity.kt
│   ├── ConstraintLayout1Activity.kt
│   ├── ConstraintLayout2Activity.kt
│   ├── ComposeActivity.kt
│   └── ui/TaskListScreen.kt
├── app/src/main/res/layout/      # 各界面布局文件
├── app/src/main/res/drawable/    # 单元格/键位/图标等矢量资源
└── docs/screenshots/             # 运行效果截图
```

## 技术要点

- `LinearLayout`：`layout_weight` 均分宽高，实现等宽等高的 4×4 网格。
- `TableLayout`：`TableRow` + `stretchColumns` 实现菜单两列对齐。
- `ConstraintLayout`：使用 `createHorizontalChain` / `createVerticalChain`（XML 中的双向约束 + `chainStyle`）排布计算器按键。
- `ConstraintLayout`：通过 `toStartOf` / `toEndOf` 建立 DCA、MARS 交换块，`Switch` 与底部 `DEPART` 按钮的完整约束。
- Jetpack Compose：`mutableStateListOf` 管理任务状态，`LazyColumn` + `Checkbox` + `TextDecoration.LineThrough` 实现完成态与实时计数。

## 运行环境

- Android Studio（AGP 8.12.2 / Gradle 8.14.3）
- JDK 17+
- compileSdk 36，minSdk 24
- 依赖仓库使用阿里云镜像 + Google + Maven Central

```bash
# 命令行构建
./gradlew assembleDebug
```

在 Android Studio 中打开本目录，选择设备后运行 `app` 模块即可。
