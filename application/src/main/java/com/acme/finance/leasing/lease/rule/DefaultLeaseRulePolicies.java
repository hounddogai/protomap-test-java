package com.acme.finance.leasing.lease.rule;

import java.util.Locale;

public final class DefaultLeaseRulePolicies {
    private DefaultLeaseRulePolicies() {}

    /** Names the band a default lease rule score falls in. */
    public static String classifyDefaultLeaseRule(double score) {
        if (score < 5.3) {
            return "low";
        }
        if (score < 53.1) {
            return "medium";
        }
        if (score < 79.0) {
            return "high";
        }
        return "watch";
    }

    /** Puts a default lease rule code in its canonical DLR- form. */
    public static String normalizeDefaultLeaseRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DLR-")) {
            return clean;
        }
        return String.format("DLR-%s", clean.replace(" ", "-"));
    }
}
