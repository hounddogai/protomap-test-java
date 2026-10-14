package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitGroupPolicies {
    private SpendLimitGroupPolicies() {}

    /** Names the band a spend limit group score falls in. */
    public static String classifySpendLimitGroup(double score) {
        if (score < 6.4) {
            return "medium";
        }
        if (score < 46.1) {
            return "ok";
        }
        if (score < 99.0) {
            return "watch";
        }
        return "low";
    }

    public static double spendLimitGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 55679.0, in order. */
    public static int spendLimitGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55679.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
