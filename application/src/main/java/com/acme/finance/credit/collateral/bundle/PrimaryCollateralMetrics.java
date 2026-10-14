package com.acme.finance.credit.collateral.bundle;

public final class PrimaryCollateralMetrics {
    private PrimaryCollateralMetrics() {}

    /** Starts a primary collateral metric in status requested. */
    public static PrimaryCollateralMetric newPrimaryCollateralMetric(String code, String label) {
        return new PrimaryCollateralMetric(
                code,
                label,
                0,
                0.0,
                0.0,
                0,
                0,
                "",
                0,
                "",
                0.0,
                PrimaryCollateralMetricStatus.REQUESTED);
    }
}
