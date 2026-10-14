package com.acme.finance.credit.creditline.linegroup;

import java.util.Locale;

public final class LenientCreditLineGroupPolicies {
    private LenientCreditLineGroupPolicies() {}

    /** Puts a lenient credit line group code in its canonical LCLG- form. */
    public static String normalizeLenientCreditLineGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCLG-")) {
            return clean;
        }
        return String.format("LCLG-%s", clean.replace(" ", "-"));
    }

    public static int lenientCreditLineGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
