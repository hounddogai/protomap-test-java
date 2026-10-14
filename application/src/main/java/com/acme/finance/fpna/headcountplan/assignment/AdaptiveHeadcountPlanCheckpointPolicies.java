package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveHeadcountPlanCheckpointPolicies {
    private AdaptiveHeadcountPlanCheckpointPolicies() {}

    /** Puts a adaptive headcount plan checkpoint code in its canonical AHPC- form. */
    public static String normalizeAdaptiveHeadcountPlanCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AHPC-")) {
            return clean;
        }
        return String.format("AHPC-%s", clean.replace(" ", "-"));
    }

    public static double adaptiveHeadcountPlanCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a adaptive headcount plan checkpoint score falls in. */
    public static String classifyAdaptiveHeadcountPlanCheckpoint(double score) {
        if (score < 7.6) {
            return "low";
        }
        if (score < 36.4) {
            return "critical";
        }
        if (score < 43.2) {
            return "watch";
        }
        if (score < 44.1) {
            return "ok";
        }
        return "medium";
    }
}
