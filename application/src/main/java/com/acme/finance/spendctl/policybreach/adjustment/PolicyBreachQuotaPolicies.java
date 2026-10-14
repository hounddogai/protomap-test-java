package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.Locale;

public final class PolicyBreachQuotaPolicies {
    private PolicyBreachQuotaPolicies() {}

    /** Puts a policy breach quota code in its canonical PBQ- form. */
    public static String normalizePolicyBreachQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBQ-")) {
            return clean;
        }
        return String.format("PBQ-%s", clean.replace(" ", "-"));
    }

    public static int policyBreachQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
