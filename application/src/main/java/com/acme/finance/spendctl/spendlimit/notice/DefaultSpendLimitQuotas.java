package com.acme.finance.spendctl.spendlimit.notice;

public final class DefaultSpendLimitQuotas {
    private DefaultSpendLimitQuotas() {}

    /** Starts a default spend limit quota in status new. */
    public static DefaultSpendLimitQuota newDefaultSpendLimitQuota(String code, String name) {
        return new DefaultSpendLimitQuota(code, name, 0.0, 0, "", DefaultSpendLimitQuotaStatus.NEW);
    }
}
