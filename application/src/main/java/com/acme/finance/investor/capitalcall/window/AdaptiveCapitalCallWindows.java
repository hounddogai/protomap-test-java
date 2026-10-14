package com.acme.finance.investor.capitalcall.window;

public final class AdaptiveCapitalCallWindows {
    private AdaptiveCapitalCallWindows() {}

    /** Starts a adaptive capital call window in status draft. */
    public static AdaptiveCapitalCallWindow newAdaptiveCapitalCallWindow(String code, String title) {
        return new AdaptiveCapitalCallWindow(
                code,
                title,
                0.0,
                "",
                "",
                0.0,
                0,
                0,
                false,
                AdaptiveCapitalCallWindowStatus.DRAFT);
    }
}
