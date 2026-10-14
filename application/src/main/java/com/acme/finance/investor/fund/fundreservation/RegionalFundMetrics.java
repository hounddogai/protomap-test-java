package com.acme.finance.investor.fund.fundreservation;

public final class RegionalFundMetrics {
    private RegionalFundMetrics() {}

    /** Starts a regional fund metric in status planned. */
    public static RegionalFundMetric newRegionalFundMetric(String code, String name) {
        return new RegionalFundMetric(code, name, 0, 0, 0, 0, "", RegionalFundMetricStatus.PLANNED);
    }
}
