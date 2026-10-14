package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CashPositionRulePolicies {
    private CashPositionRulePolicies() {}

    public static String cashPositionRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a cash position rule score falls in. */
    public static String classifyCashPositionRule(double score) {
        if (score < 7.1) {
            return "high";
        }
        if (score < 20.0) {
            return "minimal";
        }
        if (score < 64.8) {
            return "ok";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 12283.0, in order. */
    public static int cashPositionRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12283.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
