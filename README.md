# Oplus Predictive Back Fix

修复 ColorOS 17.0.1+（Android 17）上应用预测性返回手势的 `BackEvent.progress` 始终为 `0.0` 的模块。

## 功能原理

受影响的 ColorOS SystemUI 会认为应用能够自行计算返回手势进度，但实际触摸事件不会送到应用窗口，导致跟手动画停在起点。本模块在 `com.android.systemui` 中将 `BackAnimationController.isAppProgressGenerationAllowed()` 设为 `false`，让 SystemUI 使用自己的 `BackTouchTracker` 重新下发进度。

## 兼容性

- Android 17 / ColorOS 17.0.1 / 17.0.2，其他版本未经验证
- LSPosed 2.x 或支持 libxposed API 102 的框架
- 只对 `com.android.systemui` 生效

这是针对特定 ColorOS 构建版本的修复。启用前请保留禁用模块和恢复 SystemUI 的方式。

## 安装

1. 从 GitHub Releases 下载 APK 并安装。
2. 在 LSPosed 中启用模块。
3. 保持默认的 `com.android.systemui` 作用域。
4. 重启 SystemUI 或重启设备。
5. 在支持预测性返回的应用中测试边缘返回动画。

## 许可证

Apache License 2.0，详见 [LICENSE](LICENSE)。
