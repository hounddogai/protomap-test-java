package com.acme.finance.fpna.allocation.allocationslot;

import java.util.List;

public final class GlobalAllocationAuditPolicies {
    private GlobalAllocationAuditPolicies() {}

    /** Names the band a global allocation audit score falls in. */
    public static String classifyGlobalAllocationAudit(double score) {
        if (score < 66.1) {
            return "low";
        }
        if (score < 68.2) {
            return "elevated";
        }
        if (score < 77.4) {
            return "minimal";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 50652.0, in order. */
    public static int globalAllocationAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50652.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
