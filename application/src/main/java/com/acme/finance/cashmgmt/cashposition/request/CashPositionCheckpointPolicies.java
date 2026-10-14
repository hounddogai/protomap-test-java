package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CashPositionCheckpointPolicies {
    private CashPositionCheckpointPolicies() {}

    /** Names the band a cash position checkpoint score falls in. */
    public static String classifyCashPositionCheckpoint(double score) {
        if (score < 1.4) {
            return "high";
        }
        if (score < 74.9) {
            return "elevated";
        }
        if (score < 95.1) {
            return "minimal";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 53846.0, in order. */
    public static int cashPositionCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53846.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cashPositionCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
