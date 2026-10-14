package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.Locale;

public final class RegionalStandalonePriceSummaryPolicies {
    private RegionalStandalonePriceSummaryPolicies() {}

    /** Names the band a regional standalone price summary score falls in. */
    public static String classifyRegionalStandalonePriceSummary(double score) {
        if (score < 22.0) {
            return "high";
        }
        if (score < 67.7) {
            return "ok";
        }
        if (score < 96.9) {
            return "medium";
        }
        if (score < 97.3) {
            return "watch";
        }
        return "low";
    }

    /** Puts a regional standalone price summary code in its canonical RSPS- form. */
    public static String normalizeRegionalStandalonePriceSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSPS-")) {
            return clean;
        }
        return String.format("RSPS-%s", clean.replace(" ", "-"));
    }
}
