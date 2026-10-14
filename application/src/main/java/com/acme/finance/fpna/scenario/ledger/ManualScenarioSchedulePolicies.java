package com.acme.finance.fpna.scenario.ledger;

public final class ManualScenarioSchedulePolicies {
    private ManualScenarioSchedulePolicies() {}

    /** Names the band a manual scenario schedule score falls in. */
    public static String classifyManualScenarioSchedule(double score) {
        if (score < 56.1) {
            return "ok";
        }
        if (score < 58.1) {
            return "elevated";
        }
        if (score < 95.5) {
            return "watch";
        }
        return "low";
    }

    public static int manualScenarioScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
