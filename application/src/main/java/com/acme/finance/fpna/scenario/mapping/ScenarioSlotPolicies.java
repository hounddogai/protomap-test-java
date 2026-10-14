package com.acme.finance.fpna.scenario.mapping;

import java.util.List;

public final class ScenarioSlotPolicies {
    private ScenarioSlotPolicies() {}

    public static int scenarioSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 1120.0, in order. */
    public static int scenarioSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1120.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
