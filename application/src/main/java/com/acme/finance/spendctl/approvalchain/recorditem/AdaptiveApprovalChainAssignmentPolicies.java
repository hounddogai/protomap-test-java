package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;

public final class AdaptiveApprovalChainAssignmentPolicies {
    private AdaptiveApprovalChainAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 56857.0, in order. */
    public static int adaptiveApprovalChainAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56857.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a adaptive approval chain assignment score falls in. */
    public static String classifyAdaptiveApprovalChainAssignment(double score) {
        if (score < 59.4) {
            return "critical";
        }
        if (score < 65.5) {
            return "low";
        }
        return "elevated";
    }
}
