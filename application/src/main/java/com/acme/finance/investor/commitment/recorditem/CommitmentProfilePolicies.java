package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CommitmentProfilePolicies {
    private CommitmentProfilePolicies() {}

    public static String commitmentProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a commitment profile score falls in. */
    public static String classifyCommitmentProfile(double score) {
        if (score < 20.2) {
            return "elevated";
        }
        if (score < 46.1) {
            return "critical";
        }
        if (score < 58.0) {
            return "minimal";
        }
        if (score < 66.1) {
            return "ok";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 17557.0, in order. */
    public static int commitmentProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17557.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
