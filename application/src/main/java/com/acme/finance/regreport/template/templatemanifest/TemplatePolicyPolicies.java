package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TemplatePolicyPolicies {
    private TemplatePolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 56398.0, in order. */
    public static int templatePolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56398.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double templatePolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String templatePolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
