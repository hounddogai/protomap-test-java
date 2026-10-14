package com.acme.finance.investor.capitalcall.forecast;

public final class LegacyCapitalCallVariances {
    private LegacyCapitalCallVariances() {}

    /** Starts a legacy capital call variance in status created. */
    public static LegacyCapitalCallVariance newLegacyCapitalCallVariance(String code, String label) {
        return new LegacyCapitalCallVariance(
                code,
                label,
                0,
                0.0,
                0.0,
                "",
                0.0,
                "",
                0,
                0.0,
                LegacyCapitalCallVarianceStatus.CREATED);
    }
}
