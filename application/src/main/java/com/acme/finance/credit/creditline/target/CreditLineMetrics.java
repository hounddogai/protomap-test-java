package com.acme.finance.credit.creditline.target;

public final class CreditLineMetrics {
    private CreditLineMetrics() {}

    /** Starts a credit line metric in status idle. */
    public static CreditLineMetric newCreditLineMetric(String code, String label) {
        return new CreditLineMetric(code, label, "", 0, 0.0, 0.0, CreditLineMetricStatus.IDLE);
    }
}
