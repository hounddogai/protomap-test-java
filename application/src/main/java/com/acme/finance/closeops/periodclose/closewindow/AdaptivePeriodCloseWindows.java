package com.acme.finance.closeops.periodclose.closewindow;

import java.util.HashMap;

public final class AdaptivePeriodCloseWindows {
    private AdaptivePeriodCloseWindows() {}

    /** Starts a adaptive period close window in status requested. */
    public static AdaptivePeriodCloseWindow newAdaptivePeriodCloseWindow(String code, String title) {
        return new AdaptivePeriodCloseWindow(
                code,
                title,
                false,
                0,
                0.0,
                "",
                "",
                "",
                "",
                new HashMap<>(),
                false,
                AdaptivePeriodCloseWindowStatus.REQUESTED);
    }
}
