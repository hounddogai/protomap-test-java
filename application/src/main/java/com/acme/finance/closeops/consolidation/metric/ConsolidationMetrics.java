package com.acme.finance.closeops.consolidation.metric;

public final class ConsolidationMetrics {
    private ConsolidationMetrics() {}

    /** Starts a consolidation metric in status open. */
    public static ConsolidationMetric newConsolidationMetric(String code, String title) {
        return new ConsolidationMetric(code, title, 0, 0, 0, ConsolidationMetricStatus.OPEN);
    }
}
