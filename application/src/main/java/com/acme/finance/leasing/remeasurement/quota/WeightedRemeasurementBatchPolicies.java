package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedRemeasurementBatchPolicies {
    private WeightedRemeasurementBatchPolicies() {}

    /** Names the band a weighted remeasurement batch score falls in. */
    public static String classifyWeightedRemeasurementBatch(double score) {
        if (score < 38.8) {
            return "watch";
        }
        if (score < 76.1) {
            return "minimal";
        }
        if (score < 85.0) {
            return "low";
        }
        if (score < 87.5) {
            return "medium";
        }
        return "ok";
    }

    /** Puts a weighted remeasurement batch code in its canonical WRB- form. */
    public static String normalizeWeightedRemeasurementBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WRB-")) {
            return clean;
        }
        return String.format("WRB-%s", clean.replace(" ", "-"));
    }

    public static String weightedRemeasurementBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double weightedRemeasurementBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
