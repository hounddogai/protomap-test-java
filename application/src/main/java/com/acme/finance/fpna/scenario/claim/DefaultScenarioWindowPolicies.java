package com.acme.finance.fpna.scenario.claim;

import java.util.List;

public final class DefaultScenarioWindowPolicies {
    private DefaultScenarioWindowPolicies() {}

    public static int defaultScenarioWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 71185.0, in order. */
    public static int defaultScenarioWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71185.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
