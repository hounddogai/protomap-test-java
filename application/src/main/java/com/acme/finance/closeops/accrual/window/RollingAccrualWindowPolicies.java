package com.acme.finance.closeops.accrual.window;

import java.util.Locale;

public final class RollingAccrualWindowPolicies {
    private RollingAccrualWindowPolicies() {}

    /** Puts a rolling accrual window code in its canonical RAW- form. */
    public static String normalizeRollingAccrualWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAW-")) {
            return clean;
        }
        return String.format("RAW-%s", clean.replace(" ", "-"));
    }

    public static int rollingAccrualWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
