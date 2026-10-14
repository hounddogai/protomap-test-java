package com.acme.finance.credit.collateral.segment;

import java.util.Locale;

public final class LenientCollateralDigestPolicies {
    private LenientCollateralDigestPolicies() {}

    /** Puts a lenient collateral digest code in its canonical LCD- form. */
    public static String normalizeLenientCollateralDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCD-")) {
            return clean;
        }
        return String.format("LCD-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient collateral digest score falls in. */
    public static String classifyLenientCollateralDigest(double score) {
        if (score < 14.4) {
            return "critical";
        }
        if (score < 39.8) {
            return "medium";
        }
        if (score < 40.3) {
            return "minimal";
        }
        return "ok";
    }

    public static int lenientCollateralDigestSpan(int start, int end) {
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
