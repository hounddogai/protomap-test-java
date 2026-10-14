package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedRemeasurementTemplatePolicies {
    private WeightedRemeasurementTemplatePolicies() {}

    /** Puts a weighted remeasurement template code in its canonical WRT- form. */
    public static String normalizeWeightedRemeasurementTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WRT-")) {
            return clean;
        }
        return String.format("WRT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a weighted remeasurement template score falls in. */
    public static String classifyWeightedRemeasurementTemplate(double score) {
        if (score < 23.5) {
            return "high";
        }
        if (score < 34.3) {
            return "ok";
        }
        if (score < 52.4) {
            return "elevated";
        }
        if (score < 90.7) {
            return "low";
        }
        return "critical";
    }

    public static int weightedRemeasurementTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double weightedRemeasurementTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
