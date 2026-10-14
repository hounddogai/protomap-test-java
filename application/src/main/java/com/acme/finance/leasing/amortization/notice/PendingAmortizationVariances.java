package com.acme.finance.leasing.amortization.notice;

public final class PendingAmortizationVariances {
    private PendingAmortizationVariances() {}

    /** Starts a pending amortization variance in status draft. */
    public static PendingAmortizationVariance newPendingAmortizationVariance(String code, String title) {
        return new PendingAmortizationVariance(
                code,
                title,
                0,
                0,
                0,
                "",
                "",
                0,
                "",
                "",
                0,
                PendingAmortizationVarianceStatus.DRAFT);
    }
}
