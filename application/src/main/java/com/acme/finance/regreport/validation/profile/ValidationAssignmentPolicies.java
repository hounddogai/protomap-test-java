package com.acme.finance.regreport.validation.profile;

import java.util.List;
import java.util.Locale;

public final class ValidationAssignmentPolicies {
    private ValidationAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 89617.0, in order. */
    public static int validationAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89617.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int validationAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a validation assignment code in its canonical VA- form. */
    public static String normalizeValidationAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VA-")) {
            return clean;
        }
        return String.format("VA-%s", clean.replace(" ", "-"));
    }
}
