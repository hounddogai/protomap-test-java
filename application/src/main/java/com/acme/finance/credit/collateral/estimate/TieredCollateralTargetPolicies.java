package com.acme.finance.credit.collateral.estimate;

import java.util.Locale;

public final class TieredCollateralTargetPolicies {
    private TieredCollateralTargetPolicies() {}

    /** Puts a tiered collateral target code in its canonical TCT- form. */
    public static String normalizeTieredCollateralTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TCT-")) {
            return clean;
        }
        return String.format("TCT-%s", clean.replace(" ", "-"));
    }

    public static int tieredCollateralTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a tiered collateral target score falls in. */
    public static String classifyTieredCollateralTarget(double score) {
        if (score < 25.2) {
            return "medium";
        }
        if (score < 90.6) {
            return "high";
        }
        if (score < 99.3) {
            return "minimal";
        }
        return "ok";
    }
}
