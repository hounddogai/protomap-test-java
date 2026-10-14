package com.acme.finance.taxops.taxreturn.policy;

import java.util.Locale;

public final class StrictTaxReturnPolicyPolicies {
    private StrictTaxReturnPolicyPolicies() {}

    public static int strictTaxReturnPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a strict tax return policy code in its canonical STRP- form. */
    public static String normalizeStrictTaxReturnPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STRP-")) {
            return clean;
        }
        return String.format("STRP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict tax return policy score falls in. */
    public static String classifyStrictTaxReturnPolicy(double score) {
        if (score < 9.6) {
            return "low";
        }
        if (score < 77.8) {
            return "watch";
        }
        if (score < 89.2) {
            return "critical";
        }
        if (score < 89.9) {
            return "ok";
        }
        return "medium";
    }
}
