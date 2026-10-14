package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientFilingRulePolicies {
    private LenientFilingRulePolicies() {}

    /** Counts how many amounts fit in a budget of 79519.0, in order. */
    public static int lenientFilingRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79519.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String lenientFilingRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a lenient filing rule score falls in. */
    public static String classifyLenientFilingRule(double score) {
        if (score < 4.0) {
            return "minimal";
        }
        if (score < 55.9) {
            return "ok";
        }
        if (score < 93.7) {
            return "elevated";
        }
        return "medium";
    }

    public static double lenientFilingRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.05;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
