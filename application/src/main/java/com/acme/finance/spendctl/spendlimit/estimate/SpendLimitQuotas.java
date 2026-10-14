package com.acme.finance.spendctl.spendlimit.estimate;

public final class SpendLimitQuotas {
    private SpendLimitQuotas() {}

    /** Starts a spend limit quota in status created. */
    public static SpendLimitQuota newSpendLimitQuota(String code, String name) {
        return new SpendLimitQuota(code, name, "", "", 0.0, 0.0, "", "", "", SpendLimitQuotaStatus.CREATED);
    }
}
