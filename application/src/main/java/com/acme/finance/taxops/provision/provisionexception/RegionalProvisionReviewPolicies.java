package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;
import java.util.Locale;

public final class RegionalProvisionReviewPolicies {
    private RegionalProvisionReviewPolicies() {}

    /** Puts a regional provision review code in its canonical RPR- form. */
    public static String normalizeRegionalProvisionReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPR-")) {
            return clean;
        }
        return String.format("RPR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 13084.0, in order. */
    public static int regionalProvisionReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13084.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
