package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PlanVersionRulePolicies {
    private PlanVersionRulePolicies() {}

    public static double planVersionRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a plan version rule code in its canonical PVR- form. */
    public static String normalizePlanVersionRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVR-")) {
            return clean;
        }
        return String.format("PVR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 67836.0, in order. */
    public static int planVersionRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67836.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
