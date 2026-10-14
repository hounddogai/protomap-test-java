package com.acme.finance.fpna.scenario.claim;

public final class DefaultScenarioWindows {
    private DefaultScenarioWindows() {}

    /** Starts a default scenario window in status idle. */
    public static DefaultScenarioWindow newDefaultScenarioWindow(String code, String name) {
        return new DefaultScenarioWindow(code, name, 0, 0.0, false, "", 0, DefaultScenarioWindowStatus.IDLE);
    }
}
