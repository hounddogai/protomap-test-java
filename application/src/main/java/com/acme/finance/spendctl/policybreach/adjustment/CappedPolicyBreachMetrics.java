package com.acme.finance.spendctl.policybreach.adjustment;

public final class CappedPolicyBreachMetrics {
    private CappedPolicyBreachMetrics() {}

    /** Starts a capped policy breach metric in status proposed. */
    public static CappedPolicyBreachMetric newCappedPolicyBreachMetric(String code, String title) {
        return new CappedPolicyBreachMetric(code, title, 0, "", 0, 0.0, 0, CappedPolicyBreachMetricStatus.PROPOSED);
    }
}
