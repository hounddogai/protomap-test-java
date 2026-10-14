package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PrimaryValidationMetricPolicies {
    private PrimaryValidationMetricPolicies() {}

    /** Puts a primary validation metric code in its canonical PVM- form. */
    public static String normalizePrimaryValidationMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVM-")) {
            return clean;
        }
        return String.format("PVM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 24884.0, in order. */
    public static int primaryValidationMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24884.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double primaryValidationMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
