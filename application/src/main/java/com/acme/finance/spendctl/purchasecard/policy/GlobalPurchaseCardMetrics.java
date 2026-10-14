package com.acme.finance.spendctl.purchasecard.policy;

public final class GlobalPurchaseCardMetrics {
    private GlobalPurchaseCardMetrics() {}

    /** Starts a global purchase card metric in status requested. */
    public static GlobalPurchaseCardMetric newGlobalPurchaseCardMetric(String code, String label) {
        return new GlobalPurchaseCardMetric(
                code,
                label,
                0.0,
                0,
                "",
                0,
                0.0,
                0.0,
                "",
                0.0,
                GlobalPurchaseCardMetricStatus.REQUESTED);
    }
}
