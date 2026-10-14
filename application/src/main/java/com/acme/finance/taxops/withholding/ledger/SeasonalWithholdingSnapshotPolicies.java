package com.acme.finance.taxops.withholding.ledger;

import java.util.Locale;

public final class SeasonalWithholdingSnapshotPolicies {
    private SeasonalWithholdingSnapshotPolicies() {}

    /** Names the band a seasonal withholding snapshot score falls in. */
    public static String classifySeasonalWithholdingSnapshot(double score) {
        if (score < 7.7) {
            return "critical";
        }
        if (score < 8.7) {
            return "medium";
        }
        if (score < 41.7) {
            return "elevated";
        }
        if (score < 48.3) {
            return "high";
        }
        return "minimal";
    }

    /** Puts a seasonal withholding snapshot code in its canonical SWS- form. */
    public static String normalizeSeasonalWithholdingSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SWS-")) {
            return clean;
        }
        return String.format("SWS-%s", clean.replace(" ", "-"));
    }
}
