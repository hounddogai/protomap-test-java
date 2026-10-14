package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.HashMap;

public final class GlobalSpendLimitOverrides {
    private GlobalSpendLimitOverrides() {}

    /** Starts a global spend limit override in status created. */
    public static GlobalSpendLimitOverride newGlobalSpendLimitOverride(String code, String label) {
        return new GlobalSpendLimitOverride(
                code,
                label,
                0.0,
                "",
                "",
                new HashMap<>(),
                "",
                "",
                0.0,
                "",
                0,
                GlobalSpendLimitOverrideStatus.CREATED);
    }
}
