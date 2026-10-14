package com.acme.finance.taxops.withholding.baseline;

public final class WithholdingMetrics {
    private WithholdingMetrics() {}

    /** Starts a withholding metric in status open. */
    public static WithholdingMetric newWithholdingMetric(String code, String name) {
        return new WithholdingMetric(code, name, 0, 0.0, 0, 0, 0.0, 0, WithholdingMetricStatus.OPEN);
    }
}
