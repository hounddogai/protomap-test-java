package com.acme.finance.credit.covenant.threshold;

import java.util.Locale;

public final class LegacyCovenantScorePolicies {
    private LegacyCovenantScorePolicies() {}

    public static int legacyCovenantScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a legacy covenant score code in its canonical LCS- form. */
    public static String normalizeLegacyCovenantScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCS-")) {
            return clean;
        }
        return String.format("LCS-%s", clean.replace(" ", "-"));
    }
}
