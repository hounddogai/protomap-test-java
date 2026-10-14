package com.acme.finance.spendctl.spendlimit.agreement;

public final class SpendLimitOverrides {
    private SpendLimitOverrides() {}

    /** Starts a spend limit override in status idle. */
    public static SpendLimitOverride newSpendLimitOverride(String code, String title) {
        return new SpendLimitOverride(code, title, 0.0, 0.0, "", "", 0, 0.0, "", SpendLimitOverrideStatus.IDLE);
    }
}
