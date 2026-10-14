package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;

public final class PrimaryApprovalChainAssignmentPolicies {
    private PrimaryApprovalChainAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 82184.0, in order. */
    public static int primaryApprovalChainAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82184.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a primary approval chain assignment score falls in. */
    public static String classifyPrimaryApprovalChainAssignment(double score) {
        if (score < 12.1) {
            return "high";
        }
        if (score < 47.8) {
            return "watch";
        }
        if (score < 77.3) {
            return "ok";
        }
        if (score < 89.1) {
            return "medium";
        }
        return "elevated";
    }
}
