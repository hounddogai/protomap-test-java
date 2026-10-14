package com.acme.finance.spendctl.spendlimit.limitrule;

public final class LegacySpendLimitWindows {
    private LegacySpendLimitWindows() {}

    /** Starts a legacy spend limit window in status new. */
    public static LegacySpendLimitWindow newLegacySpendLimitWindow(String code, String name) {
        return new LegacySpendLimitWindow(
                code,
                name,
                0,
                0.0,
                "",
                false,
                0,
                "",
                "",
                0,
                LegacySpendLimitWindowStatus.NEW);
    }
}
