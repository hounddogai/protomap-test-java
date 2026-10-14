package com.acme.finance.investor.capitalcall.estimate;

public final class CapitalCallVariances {
    private CapitalCallVariances() {}

    /** Starts a capital call variance in status created. */
    public static CapitalCallVariance newCapitalCallVariance(String code, String label) {
        return new CapitalCallVariance(
                code,
                label,
                0.0,
                "",
                false,
                "",
                0.0,
                0,
                "",
                "",
                CapitalCallVarianceStatus.CREATED);
    }
}
