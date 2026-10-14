package com.acme.finance.revrec.standaloneprice.pricetarget;

public final class PendingStandalonePriceMetrics {
    private PendingStandalonePriceMetrics() {}

    /** Starts a pending standalone price metric in status requested. */
    public static PendingStandalonePriceMetric newPendingStandalonePriceMetric(String code, String title) {
        return new PendingStandalonePriceMetric(
                code,
                title,
                "",
                "",
                "",
                0.0,
                PendingStandalonePriceMetricStatus.REQUESTED);
    }
}
