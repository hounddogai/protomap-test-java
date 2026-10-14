package com.acme.finance.credit.collateral.cycle;

import java.util.Locale;

public final class SeasonalCollateralCyclePolicies {
    private SeasonalCollateralCyclePolicies() {}

    /** Names the band a seasonal collateral cycle score falls in. */
    public static String classifySeasonalCollateralCycle(double score) {
        if (score < 6.8) {
            return "minimal";
        }
        if (score < 24.4) {
            return "ok";
        }
        if (score < 49.9) {
            return "critical";
        }
        if (score < 87.2) {
            return "watch";
        }
        return "low";
    }

    public static int seasonalCollateralCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a seasonal collateral cycle code in its canonical SCC- form. */
    public static String normalizeSeasonalCollateralCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCC-")) {
            return clean;
        }
        return String.format("SCC-%s", clean.replace(" ", "-"));
    }
}
