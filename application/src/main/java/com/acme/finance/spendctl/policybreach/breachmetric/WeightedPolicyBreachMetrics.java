package com.acme.finance.spendctl.policybreach.breachmetric;

public final class WeightedPolicyBreachMetrics {
    private WeightedPolicyBreachMetrics() {}

    /** Starts a weighted policy breach metric in status draft. */
    public static WeightedPolicyBreachMetric newWeightedPolicyBreachMetric(String code, String title) {
        return new WeightedPolicyBreachMetric(
                code,
                title,
                false,
                "",
                "",
                0.0,
                "",
                0.0,
                "",
                WeightedPolicyBreachMetricStatus.DRAFT);
    }
}
