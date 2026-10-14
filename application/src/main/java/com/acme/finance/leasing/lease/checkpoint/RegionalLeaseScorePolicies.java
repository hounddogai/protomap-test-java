package com.acme.finance.leasing.lease.checkpoint;

import java.util.Locale;

public final class RegionalLeaseScorePolicies {
    private RegionalLeaseScorePolicies() {}

    /** Puts a regional lease score code in its canonical RLS- form. */
    public static String normalizeRegionalLeaseScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RLS-")) {
            return clean;
        }
        return String.format("RLS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a regional lease score score falls in. */
    public static String classifyRegionalLeaseScore(double score) {
        if (score < 13.2) {
            return "minimal";
        }
        if (score < 72.1) {
            return "elevated";
        }
        return "ok";
    }
}
