package com.acme.finance.fpna.scenario.draft;

public final class WeightedScenarioCycles {
    private WeightedScenarioCycles() {}

    /** Starts a weighted scenario cycle in status draft. */
    public static WeightedScenarioCycle newWeightedScenarioCycle(String code, String label) {
        return new WeightedScenarioCycle(code, label, false, 0, "", WeightedScenarioCycleStatus.DRAFT);
    }
}
