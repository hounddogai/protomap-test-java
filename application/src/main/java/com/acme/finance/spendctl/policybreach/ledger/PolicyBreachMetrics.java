package com.acme.finance.spendctl.policybreach.ledger;

public final class PolicyBreachMetrics {
    private PolicyBreachMetrics() {}

    /** Starts a policy breach metric in status open. */
    public static PolicyBreachMetric newPolicyBreachMetric(String code, String title) {
        return new PolicyBreachMetric(code, title, "", 0, 0.0, 0.0, 0.0, "", PolicyBreachMetricStatus.OPEN);
    }
}
