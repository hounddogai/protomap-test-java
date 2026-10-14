package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DistributionTemplatePolicies {
    private DistributionTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 90796.0, in order. */
    public static int distributionTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90796.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double distributionTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
