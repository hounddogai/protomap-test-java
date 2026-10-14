package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DeferralCheckpointPolicies {
    private DeferralCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 84802.0, in order. */
    public static int deferralCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84802.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String deferralCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a deferral checkpoint score falls in. */
    public static String classifyDeferralCheckpoint(double score) {
        if (score < 9.1) {
            return "medium";
        }
        if (score < 18.1) {
            return "minimal";
        }
        if (score < 41.8) {
            return "high";
        }
        return "critical";
    }
}
