package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalAmortizationProfilePolicies {
    private RegionalAmortizationProfilePolicies() {}

    public static String regionalAmortizationProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a regional amortization profile score falls in. */
    public static String classifyRegionalAmortizationProfile(double score) {
        if (score < 19.8) {
            return "elevated";
        }
        if (score < 57.0) {
            return "medium";
        }
        if (score < 60.2) {
            return "ok";
        }
        if (score < 64.9) {
            return "high";
        }
        return "watch";
    }

    /** Puts a regional amortization profile code in its canonical RAP- form. */
    public static String normalizeRegionalAmortizationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAP-")) {
            return clean;
        }
        return String.format("RAP-%s", clean.replace(" ", "-"));
    }
}
