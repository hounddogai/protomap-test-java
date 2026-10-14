package com.acme.finance.regreport.validation.milestone;

import java.util.List;
import java.util.Locale;

public final class ValidationMilestonePolicies {
    private ValidationMilestonePolicies() {}

    /** Names the band a validation milestone score falls in. */
    public static String classifyValidationMilestone(double score) {
        if (score < 19.5) {
            return "critical";
        }
        if (score < 20.4) {
            return "minimal";
        }
        return "watch";
    }

    /** Puts a validation milestone code in its canonical VM- form. */
    public static String normalizeValidationMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VM-")) {
            return clean;
        }
        return String.format("VM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 29515.0, in order. */
    public static int validationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29515.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
