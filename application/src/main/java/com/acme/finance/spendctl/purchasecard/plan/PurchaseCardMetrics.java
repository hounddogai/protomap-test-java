package com.acme.finance.spendctl.purchasecard.plan;

public final class PurchaseCardMetrics {
    private PurchaseCardMetrics() {}

    /** Starts a purchase card metric in status requested. */
    public static PurchaseCardMetric newPurchaseCardMetric(String code, String label) {
        return new PurchaseCardMetric(code, label, 0, "", "", "", "", PurchaseCardMetricStatus.REQUESTED);
    }
}
