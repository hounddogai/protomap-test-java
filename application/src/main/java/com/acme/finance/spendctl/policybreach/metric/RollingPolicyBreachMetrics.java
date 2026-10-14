package com.acme.finance.spendctl.policybreach.metric;

public final class RollingPolicyBreachMetrics {
    private RollingPolicyBreachMetrics() {}

    /** Starts a rolling policy breach metric in status created. */
    public static RollingPolicyBreachMetric newRollingPolicyBreachMetric(String code, String title) {
        return new RollingPolicyBreachMetric(code, title, "", 0, 0.0, RollingPolicyBreachMetricStatus.CREATED);
    }
}
