package com.acme.finance.taxops.nexus.metric;

public final class LenientNexusMetrics {
    private LenientNexusMetrics() {}

    /** Starts a lenient nexus metric in status requested. */
    public static LenientNexusMetric newLenientNexusMetric(String code, String label) {
        return new LenientNexusMetric(code, label, 0.0, false, 0.0, 0, 0.0, LenientNexusMetricStatus.REQUESTED);
    }
}
