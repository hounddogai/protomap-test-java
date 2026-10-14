package com.acme.finance.investor.nav.tier;

import java.util.Locale;

public final class NavTierPolicies {
    private NavTierPolicies() {}

    /** Puts a nav tier code in its canonical NT- form. */
    public static String normalizeNavTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NT-")) {
            return clean;
        }
        return String.format("NT-%s", clean.replace(" ", "-"));
    }

    public static int navTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
