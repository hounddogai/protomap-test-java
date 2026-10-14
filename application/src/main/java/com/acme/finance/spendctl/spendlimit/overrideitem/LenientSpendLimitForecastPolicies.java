package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.Locale;

public final class LenientSpendLimitForecastPolicies {
    private LenientSpendLimitForecastPolicies() {}

    public static int lenientSpendLimitForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a lenient spend limit forecast code in its canonical LSLF- form. */
    public static String normalizeLenientSpendLimitForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSLF-")) {
            return clean;
        }
        return String.format("LSLF-%s", clean.replace(" ", "-"));
    }
}
