package com.acme.finance.fpna.scenario.recorditem;

public final class ScenarioPlans {
    private ScenarioPlans() {}

    /** Starts a scenario plan in status idle. */
    public static ScenarioPlan newScenarioPlan(String code, String name) {
        return new ScenarioPlan(code, name, "", 0, "", 0, "", 0.0, false, ScenarioPlanStatus.IDLE);
    }
}
