package com.acme.finance.taxops.withholding.slot;

import java.util.List;
import java.util.Locale;

public final class FallbackWithholdingExceptionPolicies {
    private FallbackWithholdingExceptionPolicies() {}

    /** Puts a fallback withholding exception code in its canonical FWE- form. */
    public static String normalizeFallbackWithholdingExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FWE-")) {
            return clean;
        }
        return String.format("FWE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a fallback withholding exception score falls in. */
    public static String classifyFallbackWithholdingException(double score) {
        if (score < 17.2) {
            return "elevated";
        }
        if (score < 99.6) {
            return "medium";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 40811.0, in order. */
    public static int fallbackWithholdingExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40811.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
