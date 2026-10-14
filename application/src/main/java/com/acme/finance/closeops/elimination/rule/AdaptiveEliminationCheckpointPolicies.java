package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveEliminationCheckpointPolicies {
    private AdaptiveEliminationCheckpointPolicies() {}

    public static String adaptiveEliminationCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a adaptive elimination checkpoint code in its canonical AEC- form. */
    public static String normalizeAdaptiveEliminationCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AEC-")) {
            return clean;
        }
        return String.format("AEC-%s", clean.replace(" ", "-"));
    }

    /** Names the band a adaptive elimination checkpoint score falls in. */
    public static String classifyAdaptiveEliminationCheckpoint(double score) {
        if (score < 19.5) {
            return "minimal";
        }
        if (score < 72.3) {
            return "ok";
        }
        if (score < 79.6) {
            return "low";
        }
        return "elevated";
    }
}
