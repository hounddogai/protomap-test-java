package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.Locale;

public final class RegionalSpendLimitManifestPolicies {
    private RegionalSpendLimitManifestPolicies() {}

    /** Puts a regional spend limit manifest code in its canonical RSLM- form. */
    public static String normalizeRegionalSpendLimitManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSLM-")) {
            return clean;
        }
        return String.format("RSLM-%s", clean.replace(" ", "-"));
    }

    public static int regionalSpendLimitManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
