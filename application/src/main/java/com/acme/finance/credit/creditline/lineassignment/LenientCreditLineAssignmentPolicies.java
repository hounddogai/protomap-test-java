package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;

public final class LenientCreditLineAssignmentPolicies {
    private LenientCreditLineAssignmentPolicies() {}

    /** Names the band a lenient credit line assignment score falls in. */
    public static String classifyLenientCreditLineAssignment(double score) {
        if (score < 54.1) {
            return "medium";
        }
        if (score < 84.8) {
            return "elevated";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 62441.0, in order. */
    public static int lenientCreditLineAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62441.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
