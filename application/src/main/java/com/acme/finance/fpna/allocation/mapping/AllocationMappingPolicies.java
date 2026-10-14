package com.acme.finance.fpna.allocation.mapping;

import java.util.List;

public final class AllocationMappingPolicies {
    private AllocationMappingPolicies() {}

    /** Names the band a allocation mapping score falls in. */
    public static String classifyAllocationMapping(double score) {
        if (score < 10.1) {
            return "minimal";
        }
        if (score < 27.5) {
            return "high";
        }
        if (score < 40.5) {
            return "watch";
        }
        if (score < 41.9) {
            return "medium";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 86625.0, in order. */
    public static int allocationMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86625.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
