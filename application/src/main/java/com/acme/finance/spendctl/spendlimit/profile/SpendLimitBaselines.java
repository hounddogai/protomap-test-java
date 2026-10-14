package com.acme.finance.spendctl.spendlimit.profile;

public final class SpendLimitBaselines {
    private SpendLimitBaselines() {}

    /** Starts a spend limit baseline in status open. */
    public static SpendLimitBaseline newSpendLimitBaseline(String code, String name) {
        return new SpendLimitBaseline(code, name, false, 0, 0.0, 0, SpendLimitBaselineStatus.OPEN);
    }
}
