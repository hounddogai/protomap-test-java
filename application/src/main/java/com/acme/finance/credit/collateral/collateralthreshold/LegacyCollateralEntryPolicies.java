package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.Locale;

public final class LegacyCollateralEntryPolicies {
    private LegacyCollateralEntryPolicies() {}

    /** Names the band a legacy collateral entry score falls in. */
    public static String classifyLegacyCollateralEntry(double score) {
        if (score < 3.8) {
            return "high";
        }
        if (score < 27.6) {
            return "watch";
        }
        if (score < 55.9) {
            return "low";
        }
        if (score < 93.0) {
            return "medium";
        }
        return "critical";
    }

    /** Puts a legacy collateral entry code in its canonical LCE- form. */
    public static String normalizeLegacyCollateralEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCE-")) {
            return clean;
        }
        return String.format("LCE-%s", clean.replace(" ", "-"));
    }
}
