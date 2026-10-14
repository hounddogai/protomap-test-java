package com.acme.finance.fpna.scenario.proposal;

import java.util.List;

public final class ScenarioBaselinePolicies {
    private ScenarioBaselinePolicies() {}

    /** Names the band a scenario baseline score falls in. */
    public static String classifyScenarioBaseline(double score) {
        if (score < 36.3) {
            return "ok";
        }
        if (score < 50.9) {
            return "watch";
        }
        if (score < 66.6) {
            return "high";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 41177.0, in order. */
    public static int scenarioBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41177.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
