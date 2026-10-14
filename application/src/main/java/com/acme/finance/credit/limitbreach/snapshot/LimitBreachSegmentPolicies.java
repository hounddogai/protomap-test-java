package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;
import java.util.Locale;

public final class LimitBreachSegmentPolicies {
    private LimitBreachSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 71305.0, in order. */
    public static int limitBreachSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71305.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a limit breach segment code in its canonical LBS- form. */
    public static String normalizeLimitBreachSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBS-")) {
            return clean;
        }
        return String.format("LBS-%s", clean.replace(" ", "-"));
    }
}
