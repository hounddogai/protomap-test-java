package com.acme.finance.credit.covenant.allocation;

public final class RegionalCovenantMetrics {
    private RegionalCovenantMetrics() {}

    /** Starts a regional covenant metric in status planned. */
    public static RegionalCovenantMetric newRegionalCovenantMetric(String code, String title) {
        return new RegionalCovenantMetric(code, title, "", "", 0, 0, 0, 0, 0, 0, RegionalCovenantMetricStatus.PLANNED);
    }
}
