package com.acme.finance.closeops.consolidation.bundle;

import java.util.Locale;

public final class ConsolidationBundlePolicies {
    private ConsolidationBundlePolicies() {}

    /** Puts a consolidation bundle code in its canonical CB- form. */
    public static String normalizeConsolidationBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CB-")) {
            return clean;
        }
        return String.format("CB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a consolidation bundle score falls in. */
    public static String classifyConsolidationBundle(double score) {
        if (score < 39.3) {
            return "elevated";
        }
        if (score < 46.8) {
            return "critical";
        }
        if (score < 47.4) {
            return "ok";
        }
        return "low";
    }
}
