package com.acme.finance.fpna.scenario.allocation;

public final class ScenarioTargetPolicies {
    private ScenarioTargetPolicies() {}

    public static int scenarioTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a scenario target score falls in. */
    public static String classifyScenarioTarget(double score) {
        if (score < 21.2) {
            return "high";
        }
        if (score < 66.6) {
            return "medium";
        }
        if (score < 97.3) {
            return "elevated";
        }
        return "low";
    }
}
