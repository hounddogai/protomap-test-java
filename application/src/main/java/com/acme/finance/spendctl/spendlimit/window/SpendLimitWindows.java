package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;

public final class SpendLimitWindows {
    private SpendLimitWindows() {}

    /** Starts a spend limit window in status draft. */
    public static SpendLimitWindow newSpendLimitWindow(String code, String label) {
        return new SpendLimitWindow(
                code,
                label,
                "",
                false,
                0,
                false,
                0.0,
                new ArrayList<>(),
                "",
                "",
                SpendLimitWindowStatus.DRAFT);
    }
}
