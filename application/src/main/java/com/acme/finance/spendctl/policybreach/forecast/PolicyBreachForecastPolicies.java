package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachForecastPolicies {
    private PolicyBreachForecastPolicies() {}

    /** Puts a policy breach forecast code in its canonical PBF- form. */
    public static String normalizePolicyBreachForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBF-")) {
            return clean;
        }
        return String.format("PBF-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 9267.0, in order. */
    public static int policyBreachForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9267.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String policyBreachForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a policy breach forecast score falls in. */
    public static String classifyPolicyBreachForecast(double score) {
        if (score < 1.1) {
            return "low";
        }
        if (score < 58.6) {
            return "high";
        }
        return "medium";
    }
}
