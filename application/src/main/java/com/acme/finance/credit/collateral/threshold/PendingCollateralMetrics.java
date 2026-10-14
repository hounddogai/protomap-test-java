package com.acme.finance.credit.collateral.threshold;

public final class PendingCollateralMetrics {
    private PendingCollateralMetrics() {}

    /** Starts a pending collateral metric in status requested. */
    public static PendingCollateralMetric newPendingCollateralMetric(String code, String title) {
        return new PendingCollateralMetric(code, title, 0, 0, "", "", 0.0, PendingCollateralMetricStatus.REQUESTED);
    }
}
