package com.acme.finance.revrec.standaloneprice.metric;

public final class StandalonePriceMetrics {
    private StandalonePriceMetrics() {}

    /** Starts a standalone price metric in status idle. */
    public static StandalonePriceMetric newStandalonePriceMetric(String code, String title) {
        return new StandalonePriceMetric(code, title, 0, 0.0, 0, "", "", StandalonePriceMetricStatus.IDLE);
    }
}
