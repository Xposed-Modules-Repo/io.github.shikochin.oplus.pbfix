package io.github.shikochin.oplus.pbfix;

import io.github.libxposed.api.XposedModule;
import java.lang.reflect.Method;

/** Restores predictive-back progress dispatch in ColorOS SystemUI. */
public final class MainHook extends XposedModule {
    private static final String SYSTEM_UI = "com.android.systemui";

    @Override
    public void onPackageLoaded(PackageLoadedParam param) {
        if (!SYSTEM_UI.equals(param.getPackageName())) return;
        try {
            Class<?> controller = Class.forName(
                    "com.android.wm.shell.back.BackAnimationController", false,
                    param.getDefaultClassLoader());
            Method method = controller.getDeclaredMethod("isAppProgressGenerationAllowed");
            hook(method).intercept(chain -> false);
            log(0, "OplusPBFix", "SystemUI predictive-back progress fallback enabled");
        } catch (Throwable t) {
            log(0, "OplusPBFix", "hook failed", t);
        }
    }
}
