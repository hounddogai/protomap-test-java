package com.acme.finance.fpna.scenario.audit;

public final class GlobalScenarioRollups {
    private GlobalScenarioRollups() {}

    /** Starts a global scenario rollup in status proposed. */
    public static GlobalScenarioRollup newGlobalScenarioRollup(String code, String name) {
        return new GlobalScenarioRollup(code, name, 0.0, 0.0, "", 0, "", 0.0, "", GlobalScenarioRollupStatus.PROPOSED);
    }
}
