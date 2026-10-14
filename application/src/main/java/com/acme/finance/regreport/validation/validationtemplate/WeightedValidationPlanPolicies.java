package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;
import java.util.Locale;

public final class WeightedValidationPlanPolicies {
    private WeightedValidationPlanPolicies() {}

    /** Counts how many amounts fit in a budget of 66953.0, in order. */
    public static int weightedValidationPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66953.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a weighted validation plan code in its canonical WVP- form. */
    public static String normalizeWeightedValidationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WVP-")) {
            return clean;
        }
        return String.format("WVP-%s", clean.replace(" ", "-"));
    }
}
