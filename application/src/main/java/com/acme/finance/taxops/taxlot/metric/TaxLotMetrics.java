package com.acme.finance.taxops.taxlot.metric;

public final class TaxLotMetrics {
    private TaxLotMetrics() {}

    /** Starts a tax lot metric in status idle. */
    public static TaxLotMetric newTaxLotMetric(String code, String name) {
        return new TaxLotMetric(code, name, "", "", 0, false, "", TaxLotMetricStatus.IDLE);
    }
}
