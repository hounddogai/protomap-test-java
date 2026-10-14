package com.acme.finance.revrec.billing.window;

import java.util.Locale;

public final class BillingPreferencePolicies {
    private BillingPreferencePolicies() {}

    /** Puts a billing preference code in its canonical BP- form. */
    public static String normalizeBillingPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BP-")) {
            return clean;
        }
        return String.format("BP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a billing preference score falls in. */
    public static String classifyBillingPreference(double score) {
        if (score < 16.2) {
            return "elevated";
        }
        if (score < 25.4) {
            return "ok";
        }
        if (score < 82.2) {
            return "minimal";
        }
        if (score < 98.1) {
            return "critical";
        }
        return "watch";
    }
}
