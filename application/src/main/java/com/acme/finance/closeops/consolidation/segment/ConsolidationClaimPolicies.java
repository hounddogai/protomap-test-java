package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ConsolidationClaimPolicies {
    private ConsolidationClaimPolicies() {}

    /** Names the band a consolidation claim score falls in. */
    public static String classifyConsolidationClaim(double score) {
        if (score < 43.0) {
            return "ok";
        }
        if (score < 44.8) {
            return "medium";
        }
        if (score < 45.1) {
            return "watch";
        }
        return "low";
    }

    /** Puts a consolidation claim code in its canonical CC- form. */
    public static String normalizeConsolidationClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CC-")) {
            return clean;
        }
        return String.format("CC-%s", clean.replace(" ", "-"));
    }

    public static String consolidationClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
