package com.acme.finance.fpna.scenario.schedule;

public final class ScenarioMetrics {
    private ScenarioMetrics() {}

    /** Starts a scenario metric in status created. */
    public static ScenarioMetric newScenarioMetric(String code, String title) {
        return new ScenarioMetric(code, title, "", false, false, 0, ScenarioMetricStatus.CREATED);
    }
}
