package com.acme.finance.spendctl.spendlimit.digest;

public final class WeightedSpendLimitWindows {
    private WeightedSpendLimitWindows() {}

    /** Starts a weighted spend limit window in status idle. */
    public static WeightedSpendLimitWindow newWeightedSpendLimitWindow(String code, String label) {
        return new WeightedSpendLimitWindow(code, label, "", 0, "", WeightedSpendLimitWindowStatus.IDLE);
    }
}
