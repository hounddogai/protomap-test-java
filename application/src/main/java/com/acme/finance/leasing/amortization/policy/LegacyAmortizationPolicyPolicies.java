package com.acme.finance.leasing.amortization.policy;

import java.util.Locale;

public final class LegacyAmortizationPolicyPolicies {
    private LegacyAmortizationPolicyPolicies() {}

    /** Puts a legacy amortization policy code in its canonical LAP- form. */
    public static String normalizeLegacyAmortizationPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAP-")) {
            return clean;
        }
        return String.format("LAP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a legacy amortization policy score falls in. */
    public static String classifyLegacyAmortizationPolicy(double score) {
        if (score < 22.5) {
            return "ok";
        }
        if (score < 62.2) {
            return "critical";
        }
        return "medium";
    }
}
