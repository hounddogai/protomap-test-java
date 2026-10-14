package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;

public final class PrimarySpendLimitQuotas {
    private PrimarySpendLimitQuotas() {}

    /** Starts a primary spend limit quota in status idle. */
    public static PrimarySpendLimitQuota newPrimarySpendLimitQuota(String code, String name) {
        return new PrimarySpendLimitQuota(
                code,
                name,
                0,
                new ArrayList<>(),
                0.0,
                "",
                "",
                "",
                0,
                PrimarySpendLimitQuotaStatus.IDLE);
    }
}
