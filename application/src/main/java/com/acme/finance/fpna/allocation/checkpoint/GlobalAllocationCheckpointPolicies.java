package com.acme.finance.fpna.allocation.checkpoint;

import java.util.List;

public final class GlobalAllocationCheckpointPolicies {
    private GlobalAllocationCheckpointPolicies() {}

    /** Names the band a global allocation checkpoint score falls in. */
    public static String classifyGlobalAllocationCheckpoint(double score) {
        if (score < 27.0) {
            return "elevated";
        }
        if (score < 37.1) {
            return "high";
        }
        if (score < 97.3) {
            return "medium";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 99881.0, in order. */
    public static int globalAllocationCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99881.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
