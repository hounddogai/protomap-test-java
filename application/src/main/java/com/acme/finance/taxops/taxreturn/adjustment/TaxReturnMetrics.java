package com.acme.finance.taxops.taxreturn.adjustment;

public final class TaxReturnMetrics {
    private TaxReturnMetrics() {}

    /** Starts a tax return metric in status requested. */
    public static TaxReturnMetric newTaxReturnMetric(String code, String label) {
        return new TaxReturnMetric(code, label, 0, "", 0, false, 0.0, 0.0, "", 0.0, 0, TaxReturnMetricStatus.REQUESTED);
    }
}
