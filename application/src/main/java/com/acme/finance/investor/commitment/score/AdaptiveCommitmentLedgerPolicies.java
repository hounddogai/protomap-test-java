package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptiveCommitmentLedgerPolicies {
    private AdaptiveCommitmentLedgerPolicies() {}

    public static int adaptiveCommitmentLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 34546.0, in order. */
    public static int adaptiveCommitmentLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34546.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double adaptiveCommitmentLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a adaptive commitment ledger score falls in. */
    public static String classifyAdaptiveCommitmentLedger(double score) {
        if (score < 68.7) {
            return "ok";
        }
        if (score < 72.8) {
            return "minimal";
        }
        if (score < 88.7) {
            return "medium";
        }
        return "elevated";
    }
}
