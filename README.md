# OplusPredictiveBackFix

ColorOS 17.0.1+（Android 17）上 `BackEvent.progress` 恒为 `0.0` 的修复模块。

## 原理

SystemUI 的 `BackAnimationController.dispatchOnBackProgressed()` 只在

```
shouldDispatchToAnimator() || mBackNavigationInfo == null || !isAppProgressGenerationAllowed()
```

成立时才把进度回调给 app。受影响的系统上 `BackNavigationInfo#isAppProgressGenerationAllowed()`
返回 `true`（认为 app 会自己用触摸事件算进度），但返回手势的触摸事件并不会送到 app 窗口，
于是 progress 一直是 0，miuix / androidx 的跟手动画全部静止。

本模块把 `isAppProgressGenerationAllowed()` 强制为 `false`，让 SystemUI 用自己
`BackTouchTracker` 的进度重新下发，全局生效。

## API 102 与静态作用域

本模块使用 `io.github.libxposed:api:102.0.0`。Java 入口位于 `META-INF/xposed/java_init.list`，静态作用域位于 `META-INF/xposed/scope.list`，并通过 `module.prop` 声明 `staticScope=true`。作用域固定为 `com.android.systemui`。

## 作用域

只需要 **系统界面（com.android.systemui）**，不需要给任何 app 加作用域。

## 构建

```bash
JAVA_HOME=<JDK 21> ANDROID_HOME=~/Library/Android/sdk \
  ./gradlew :app:assembleRelease \
  -PstoreFile=$HOME/shikochin-release.jks \
  -PstorePassword=*** -PkeyAlias=shikochin -PkeyPassword=***
```

注意：建议使用 JDK 21。若 Android Gradle Plugin 在本机的 `JdkImageTransform` 阶段失败，请检查 Android SDK 平台组件与 JDK 安装。
