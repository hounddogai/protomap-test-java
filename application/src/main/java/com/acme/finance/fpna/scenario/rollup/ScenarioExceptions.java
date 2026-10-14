package com.acme.finance.fpna.scenario.rollup;

public final class ScenarioExceptions {
    private ScenarioExceptions() {}

    /** Starts a scenario exception in status idle. */
    public static ScenarioException newScenarioException(String code, String title) {
        return new ScenarioException(code, title, 0.0, "", 0.0, ScenarioExceptionStatus.IDLE);
    }
}
