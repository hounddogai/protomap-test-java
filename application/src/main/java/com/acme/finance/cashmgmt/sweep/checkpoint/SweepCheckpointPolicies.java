package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SweepCheckpointPolicies {
    private SweepCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 53407.0, in order. */
    public static int sweepCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53407.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String sweepCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a sweep checkpoint score falls in. */
    public static String classifySweepCheckpoint(double score) {
        if (score < 5.3) {
            return "watch";
        }
        if (score < 52.4) {
            return "ok";
        }
        if (score < 54.7) {
            return "critical";
        }
        return "medium";
    }
}
