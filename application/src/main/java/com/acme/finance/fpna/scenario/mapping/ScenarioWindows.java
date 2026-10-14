package com.acme.finance.fpna.scenario.mapping;

public final class ScenarioWindows {
    private ScenarioWindows() {}

    /** Starts a scenario window in status idle. */
    public static ScenarioWindow newScenarioWindow(String code, String title) {
        return new ScenarioWindow(code, title, false, "", "", "", 0.0, ScenarioWindowStatus.IDLE);
    }
}
