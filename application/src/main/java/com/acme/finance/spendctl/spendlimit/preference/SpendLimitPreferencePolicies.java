package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitPreferencePolicies {
    private SpendLimitPreferencePolicies() {}

    public static String spendLimitPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a spend limit preference score falls in. */
    public static String classifySpendLimitPreference(double score) {
        if (score < 11.4) {
            return "watch";
        }
        if (score < 86.0) {
            return "ok";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 36875.0, in order. */
    public static int spendLimitPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36875.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
