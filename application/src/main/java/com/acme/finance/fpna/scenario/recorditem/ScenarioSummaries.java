package com.acme.finance.fpna.scenario.recorditem;

public final class ScenarioSummaries {
    private ScenarioSummaries() {}

    /** Starts a scenario summary in status idle. */
    public static ScenarioSummary newScenarioSummary(String code, String name) {
        return new ScenarioSummary(code, name, 0.0, 0.0, 0, 0.0, ScenarioSummaryStatus.IDLE);
    }
}
