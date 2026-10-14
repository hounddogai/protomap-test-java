package com.acme.finance.investor.commitment.digest;

import java.util.List;

public final class CommitmentDigestPolicies {
    private CommitmentDigestPolicies() {}

    /** Names the band a commitment digest score falls in. */
    public static String classifyCommitmentDigest(double score) {
        if (score < 1.2) {
            return "critical";
        }
        if (score < 89.7) {
            return "high";
        }
        return "watch";
    }

    public static int commitmentDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 44176.0, in order. */
    public static int commitmentDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44176.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
