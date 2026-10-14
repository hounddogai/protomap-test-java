package com.acme.finance.investor.allocation.cycle;

public final class RegionalAllocationMetrics {
    private RegionalAllocationMetrics() {}

    /** Starts a regional allocation metric in status requested. */
    public static RegionalAllocationMetric newRegionalAllocationMetric(String code, String title) {
        return new RegionalAllocationMetric(code, title, 0, 0, 0, 0, 0.0, 0, RegionalAllocationMetricStatus.REQUESTED);
    }
}
