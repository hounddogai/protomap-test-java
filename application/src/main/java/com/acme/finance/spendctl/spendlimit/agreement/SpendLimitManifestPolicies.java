package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.Locale;

public final class SpendLimitManifestPolicies {
    private SpendLimitManifestPolicies() {}

    public static int spendLimitManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a spend limit manifest code in its canonical SLM- form. */
    public static String normalizeSpendLimitManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLM-")) {
            return clean;
        }
        return String.format("SLM-%s", clean.replace(" ", "-"));
    }
}
