package com.acme.finance.fpna.scenario.scenariotemplate;

public final class RollingScenarioCycles {
    private RollingScenarioCycles() {}

    /** Starts a rolling scenario cycle in status planned. */
    public static RollingScenarioCycle newRollingScenarioCycle(String code, String name) {
        return new RollingScenarioCycle(code, name, 0, 0.0, 0.0, "", 0.0, RollingScenarioCycleStatus.PLANNED);
    }
}
