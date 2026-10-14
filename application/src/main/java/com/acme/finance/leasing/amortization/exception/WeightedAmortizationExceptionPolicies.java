package com.acme.finance.leasing.amortization.exception;

import java.util.Locale;

public final class WeightedAmortizationExceptionPolicies {
    private WeightedAmortizationExceptionPolicies() {}

    public static int weightedAmortizationExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a weighted amortization exception score falls in. */
    public static String classifyWeightedAmortizationException(double score) {
        if (score < 28.0) {
            return "medium";
        }
        if (score < 47.3) {
            return "low";
        }
        if (score < 61.7) {
            return "critical";
        }
        return "elevated";
    }

    /** Puts a weighted amortization exception code in its canonical WAE- form. */
    public static String normalizeWeightedAmortizationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WAE-")) {
            return clean;
        }
        return String.format("WAE-%s", clean.replace(" ", "-"));
    }
}
