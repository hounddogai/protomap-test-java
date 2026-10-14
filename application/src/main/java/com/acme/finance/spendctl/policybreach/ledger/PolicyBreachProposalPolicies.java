package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;

public final class PolicyBreachProposalPolicies {
    private PolicyBreachProposalPolicies() {}

    /** Names the band a policy breach proposal score falls in. */
    public static String classifyPolicyBreachProposal(double score) {
        if (score < 22.3) {
            return "low";
        }
        if (score < 66.3) {
            return "high";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 34894.0, in order. */
    public static int policyBreachProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34894.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
