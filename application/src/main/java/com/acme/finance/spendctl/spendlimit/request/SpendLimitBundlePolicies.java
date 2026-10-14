package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitBundlePolicies {
    private SpendLimitBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 76325.0, in order. */
    public static int spendLimitBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76325.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double spendLimitBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a spend limit bundle score falls in. */
    public static String classifySpendLimitBundle(double score) {
        if (score < 81.5) {
            return "ok";
        }
        if (score < 90.6) {
            return "medium";
        }
        if (score < 95.4) {
            return "low";
        }
        return "minimal";
    }
}
