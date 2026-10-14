package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.Locale;

public final class RollingStatutoryReturnEstimatePolicies {
    private RollingStatutoryReturnEstimatePolicies() {}

    /** Names the band a rolling statutory return estimate score falls in. */
    public static String classifyRollingStatutoryReturnEstimate(double score) {
        if (score < 40.5) {
            return "elevated";
        }
        if (score < 71.2) {
            return "watch";
        }
        return "high";
    }

    /** Puts a rolling statutory return estimate code in its canonical RSRE- form. */
    public static String normalizeRollingStatutoryReturnEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSRE-")) {
            return clean;
        }
        return String.format("RSRE-%s", clean.replace(" ", "-"));
    }
}
