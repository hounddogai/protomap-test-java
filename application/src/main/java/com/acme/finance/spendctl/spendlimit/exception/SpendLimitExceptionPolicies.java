package com.acme.finance.spendctl.spendlimit.exception;

import java.util.Locale;

public final class SpendLimitExceptionPolicies {
    private SpendLimitExceptionPolicies() {}

    /** Puts a spend limit exception code in its canonical SLE- form. */
    public static String normalizeSpendLimitExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLE-")) {
            return clean;
        }
        return String.format("SLE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a spend limit exception score falls in. */
    public static String classifySpendLimitException(double score) {
        if (score < 6.2) {
            return "elevated";
        }
        if (score < 32.1) {
            return "watch";
        }
        if (score < 53.3) {
            return "high";
        }
        return "medium";
    }
}
