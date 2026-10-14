package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RemeasurementBatchPolicies {
    private RemeasurementBatchPolicies() {}

    public static String remeasurementBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a remeasurement batch score falls in. */
    public static String classifyRemeasurementBatch(double score) {
        if (score < 23.8) {
            return "medium";
        }
        if (score < 28.6) {
            return "critical";
        }
        return "high";
    }

    /** Puts a remeasurement batch code in its canonical RB- form. */
    public static String normalizeRemeasurementBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }
}
