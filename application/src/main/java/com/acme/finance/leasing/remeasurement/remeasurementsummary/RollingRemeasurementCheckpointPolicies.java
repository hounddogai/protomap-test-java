package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.Locale;

public final class RollingRemeasurementCheckpointPolicies {
    private RollingRemeasurementCheckpointPolicies() {}

    /** Names the band a rolling remeasurement checkpoint score falls in. */
    public static String classifyRollingRemeasurementCheckpoint(double score) {
        if (score < 30.2) {
            return "elevated";
        }
        if (score < 35.2) {
            return "watch";
        }
        if (score < 68.7) {
            return "critical";
        }
        return "ok";
    }

    public static int rollingRemeasurementCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a rolling remeasurement checkpoint code in its canonical RRC- form. */
    public static String normalizeRollingRemeasurementCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RRC-")) {
            return clean;
        }
        return String.format("RRC-%s", clean.replace(" ", "-"));
    }
}
