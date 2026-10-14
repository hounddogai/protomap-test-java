package com.acme.finance.credit.covenant.preference;

import java.util.Locale;

public final class CovenantPreferencePolicies {
    private CovenantPreferencePolicies() {}

    /** Puts a covenant preference code in its canonical CP- form. */
    public static String normalizeCovenantPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CP-")) {
            return clean;
        }
        return String.format("CP-%s", clean.replace(" ", "-"));
    }

    public static int covenantPreferenceSpan(int start, int end) {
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
