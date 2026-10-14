package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientCommitmentBundlePolicies {
    private LenientCommitmentBundlePolicies() {}

    /** Names the band a lenient commitment bundle score falls in. */
    public static String classifyLenientCommitmentBundle(double score) {
        if (score < 61.4) {
            return "medium";
        }
        if (score < 70.2) {
            return "critical";
        }
        if (score < 74.3) {
            return "high";
        }
        return "watch";
    }

    public static double lenientCommitmentBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 90445.0, in order. */
    public static int lenientCommitmentBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90445.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
