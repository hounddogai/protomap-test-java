package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;
import java.util.Locale;

public final class LenientRatingWindowPolicies {
    private LenientRatingWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 61435.0, in order. */
    public static int lenientRatingWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61435.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a lenient rating window code in its canonical LRW- form. */
    public static String normalizeLenientRatingWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRW-")) {
            return clean;
        }
        return String.format("LRW-%s", clean.replace(" ", "-"));
    }
}
