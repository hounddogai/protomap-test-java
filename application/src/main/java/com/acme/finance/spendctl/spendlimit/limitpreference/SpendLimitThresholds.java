package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;

public final class SpendLimitThresholds {
    private SpendLimitThresholds() {}

    /** Starts a spend limit threshold in status requested. */
    public static SpendLimitThreshold newSpendLimitThreshold(String code, String label) {
        return new SpendLimitThreshold(
                code,
                label,
                new ArrayList<>(),
                0,
                0,
                0.0,
                0.0,
                "",
                0,
                SpendLimitThresholdStatus.REQUESTED);
    }
}
