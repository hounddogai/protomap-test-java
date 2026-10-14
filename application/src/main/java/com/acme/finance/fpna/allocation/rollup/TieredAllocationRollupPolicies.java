package com.acme.finance.fpna.allocation.rollup;

import java.util.Locale;

public final class TieredAllocationRollupPolicies {
    private TieredAllocationRollupPolicies() {}

    /** Names the band a tiered allocation rollup score falls in. */
    public static String classifyTieredAllocationRollup(double score) {
        if (score < 18.3) {
            return "high";
        }
        if (score < 54.2) {
            return "low";
        }
        if (score < 63.8) {
            return "medium";
        }
        if (score < 98.6) {
            return "ok";
        }
        return "critical";
    }

    /** Puts a tiered allocation rollup code in its canonical TAR- form. */
    public static String normalizeTieredAllocationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAR-")) {
            return clean;
        }
        return String.format("TAR-%s", clean.replace(" ", "-"));
    }
}
