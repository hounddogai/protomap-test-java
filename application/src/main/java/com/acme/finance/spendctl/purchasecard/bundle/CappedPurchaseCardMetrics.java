package com.acme.finance.spendctl.purchasecard.bundle;

public final class CappedPurchaseCardMetrics {
    private CappedPurchaseCardMetrics() {}

    /** Starts a capped purchase card metric in status created. */
    public static CappedPurchaseCardMetric newCappedPurchaseCardMetric(String code, String title) {
        return new CappedPurchaseCardMetric(
                code,
                title,
                "",
                "",
                "",
                "",
                0.0,
                0,
                "",
                CappedPurchaseCardMetricStatus.CREATED);
    }
}
