package com.acme.finance.cashmgmt.pool.threshold;

import java.util.Locale;

public final class TieredPoolBudgetPolicies {
    private TieredPoolBudgetPolicies() {}

    /** Names the band a tiered pool budget score falls in. */
    public static String classifyTieredPoolBudget(double score) {
        if (score < 24.8) {
            return "medium";
        }
        if (score < 72.8) {
            return "low";
        }
        return "watch";
    }

    /** Puts a tiered pool budget code in its canonical TPB- form. */
    public static String normalizeTieredPoolBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPB-")) {
            return clean;
        }
        return String.format("TPB-%s", clean.replace(" ", "-"));
    }
}
