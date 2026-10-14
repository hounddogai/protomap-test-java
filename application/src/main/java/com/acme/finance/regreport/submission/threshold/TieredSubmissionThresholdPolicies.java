package com.acme.finance.regreport.submission.threshold;

import java.util.List;
import java.util.Locale;

public final class TieredSubmissionThresholdPolicies {
    private TieredSubmissionThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 16755.0, in order. */
    public static int tieredSubmissionThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16755.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a tiered submission threshold code in its canonical TST- form. */
    public static String normalizeTieredSubmissionThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TST-")) {
            return clean;
        }
        return String.format("TST-%s", clean.replace(" ", "-"));
    }
}
