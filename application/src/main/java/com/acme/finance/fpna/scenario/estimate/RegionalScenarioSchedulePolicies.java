package com.acme.finance.fpna.scenario.estimate;

public final class RegionalScenarioSchedulePolicies {
    private RegionalScenarioSchedulePolicies() {}

    public static int regionalScenarioScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a regional scenario schedule score falls in. */
    public static String classifyRegionalScenarioSchedule(double score) {
        if (score < 36.6) {
            return "critical";
        }
        if (score < 62.8) {
            return "medium";
        }
        return "elevated";
    }
}
