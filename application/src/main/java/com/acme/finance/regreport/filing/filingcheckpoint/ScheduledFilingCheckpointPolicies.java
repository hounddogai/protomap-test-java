package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledFilingCheckpointPolicies {
    private ScheduledFilingCheckpointPolicies() {}

    /** Names the band a scheduled filing checkpoint score falls in. */
    public static String classifyScheduledFilingCheckpoint(double score) {
        if (score < 23.1) {
            return "minimal";
        }
        if (score < 42.1) {
            return "critical";
        }
        if (score < 49.2) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a scheduled filing checkpoint code in its canonical SFC- form. */
    public static String normalizeScheduledFilingCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFC-")) {
            return clean;
        }
        return String.format("SFC-%s", clean.replace(" ", "-"));
    }

    public static double scheduledFilingCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
