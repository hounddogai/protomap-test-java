package com.acme.finance.credit.collateral.baseline;

public final class CollateralMetrics {
    private CollateralMetrics() {}

    /** Starts a collateral metric in status open. */
    public static CollateralMetric newCollateralMetric(String code, String label) {
        return new CollateralMetric(code, label, false, "", "", 0, "", "", 0, "", CollateralMetricStatus.OPEN);
    }
}
