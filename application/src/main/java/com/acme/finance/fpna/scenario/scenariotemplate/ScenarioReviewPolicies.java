package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.List;

public final class ScenarioReviewPolicies {
    private ScenarioReviewPolicies() {}

    public static int scenarioReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 62097.0, in order. */
    public static int scenarioReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62097.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
