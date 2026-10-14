package com.acme.finance.fpna.variance.threshold;

import java.util.List;
import java.util.Locale;

public final class VarianceThresholdPolicies {
    private VarianceThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 59578.0, in order. */
    public static int varianceThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59578.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a variance threshold code in its canonical VT- form. */
    public static String normalizeVarianceThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VT-")) {
            return clean;
        }
        return String.format("VT-%s", clean.replace(" ", "-"));
    }
}
