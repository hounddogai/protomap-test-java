package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackEliminationManifestPolicies {
    private FallbackEliminationManifestPolicies() {}

    /** Names the band a fallback elimination manifest score falls in. */
    public static String classifyFallbackEliminationManifest(double score) {
        if (score < 1.2) {
            return "ok";
        }
        if (score < 41.3) {
            return "elevated";
        }
        if (score < 76.7) {
            return "minimal";
        }
        return "low";
    }

    public static String fallbackEliminationManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a fallback elimination manifest code in its canonical FEM- form. */
    public static String normalizeFallbackEliminationManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FEM-")) {
            return clean;
        }
        return String.format("FEM-%s", clean.replace(" ", "-"));
    }

    public static int fallbackEliminationManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
