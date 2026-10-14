package com.acme.finance.credit.covenant.metric;

public final class CovenantMetrics {
    private CovenantMetrics() {}

    /** Starts a covenant metric in status new. */
    public static CovenantMetric newCovenantMetric(String code, String name) {
        return new CovenantMetric(code, name, "", 0, 0, 0.0, "", CovenantMetricStatus.NEW);
    }
}
