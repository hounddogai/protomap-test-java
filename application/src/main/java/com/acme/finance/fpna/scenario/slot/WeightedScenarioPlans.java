package com.acme.finance.fpna.scenario.slot;

public final class WeightedScenarioPlans {
    private WeightedScenarioPlans() {}

    /** Starts a weighted scenario plan in status new. */
    public static WeightedScenarioPlan newWeightedScenarioPlan(String code, String title) {
        return new WeightedScenarioPlan(
                code,
                title,
                0,
                0,
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                0.0,
                WeightedScenarioPlanStatus.NEW);
    }
}
