package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class NavTemplatePolicies {
    private NavTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 92301.0, in order. */
    public static int navTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92301.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a nav template score falls in. */
    public static String classifyNavTemplate(double score) {
        if (score < 40.6) {
            return "critical";
        }
        if (score < 45.9) {
            return "watch";
        }
        return "minimal";
    }

    public static double navTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
