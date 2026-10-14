package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class WeightedValidationMetricPolicies {
    private WeightedValidationMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 99553.0, in order. */
    public static int weightedValidationMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99553.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a weighted validation metric code in its canonical WVM- form. */
    public static String normalizeWeightedValidationMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WVM-")) {
            return clean;
        }
        return String.format("WVM-%s", clean.replace(" ", "-"));
    }

    public static double weightedValidationMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
