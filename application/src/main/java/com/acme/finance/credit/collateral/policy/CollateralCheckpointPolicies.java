package com.acme.finance.credit.collateral.policy;

import java.util.List;

public final class CollateralCheckpointPolicies {
    private CollateralCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 51724.0, in order. */
    public static int collateralCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51724.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a collateral checkpoint score falls in. */
    public static String classifyCollateralCheckpoint(double score) {
        if (score < 53.9) {
            return "low";
        }
        if (score < 95.6) {
            return "elevated";
        }
        return "minimal";
    }
}
