package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.Locale;

public final class AdaptiveCashPositionRequestPolicies {
    private AdaptiveCashPositionRequestPolicies() {}

    /** Puts a adaptive cash position request code in its canonical ACPR- form. */
    public static String normalizeAdaptiveCashPositionRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACPR-")) {
            return clean;
        }
        return String.format("ACPR-%s", clean.replace(" ", "-"));
    }

    public static int adaptiveCashPositionRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
