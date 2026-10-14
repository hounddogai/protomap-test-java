package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanBudgetPolicies {
    private HeadcountPlanBudgetPolicies() {}

    /** Puts a headcount plan budget code in its canonical HPB- form. */
    public static String normalizeHeadcountPlanBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPB-")) {
            return clean;
        }
        return String.format("HPB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 10489.0, in order. */
    public static int headcountPlanBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10489.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double headcountPlanBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
