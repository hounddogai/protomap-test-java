package com.acme.finance.credit.limitbreach.metric;

public final class LimitBreachMetrics {
    private LimitBreachMetrics() {}

    /** Starts a limit breach metric in status open. */
    public static LimitBreachMetric newLimitBreachMetric(String code, String name) {
        return new LimitBreachMetric(code, name, false, "", "", 0, 0.0, LimitBreachMetricStatus.OPEN);
    }
}
