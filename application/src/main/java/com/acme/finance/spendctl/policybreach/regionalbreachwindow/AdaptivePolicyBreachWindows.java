package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.HashMap;

public final class AdaptivePolicyBreachWindows {
    private AdaptivePolicyBreachWindows() {}

    /** Starts a adaptive policy breach window in status planned. */
    public static AdaptivePolicyBreachWindow newAdaptivePolicyBreachWindow(String code, String title) {
        return new AdaptivePolicyBreachWindow(
                code,
                title,
                0,
                new HashMap<>(),
                0,
                0,
                "",
                "",
                0.0,
                0.0,
                AdaptivePolicyBreachWindowStatus.PLANNED);
    }
}
