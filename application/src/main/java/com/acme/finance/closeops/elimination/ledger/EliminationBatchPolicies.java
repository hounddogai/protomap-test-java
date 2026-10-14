package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class EliminationBatchPolicies {
    private EliminationBatchPolicies() {}

    public static double eliminationBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a elimination batch score falls in. */
    public static String classifyEliminationBatch(double score) {
        if (score < 17.9) {
            return "critical";
        }
        if (score < 71.8) {
            return "medium";
        }
        if (score < 77.6) {
            return "minimal";
        }
        if (score < 88.6) {
            return "ok";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 9289.0, in order. */
    public static int eliminationBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9289.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
