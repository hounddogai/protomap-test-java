package com.acme.finance.taxops.nexus.template;

public final class NexusMetrics {
    private NexusMetrics() {}

    /** Starts a nexus metric in status requested. */
    public static NexusMetric newNexusMetric(String code, String label) {
        return new NexusMetric(code, label, "", "", "", false, 0.0, NexusMetricStatus.REQUESTED);
    }
}
