package com.acme.finance.credit.creditline.score;

import java.util.Locale;

public final class CreditLineScorePolicies {
    private CreditLineScorePolicies() {}

    public static int creditLineScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a credit line score code in its canonical CLS- form. */
    public static String normalizeCreditLineScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLS-")) {
            return clean;
        }
        return String.format("CLS-%s", clean.replace(" ", "-"));
    }
}
