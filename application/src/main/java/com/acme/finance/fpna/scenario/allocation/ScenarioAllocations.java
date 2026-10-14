package com.acme.finance.fpna.scenario.allocation;

public final class ScenarioAllocations {
    private ScenarioAllocations() {}

    /** Starts a scenario allocation in status created. */
    public static ScenarioAllocation newScenarioAllocation(String code, String name) {
        return new ScenarioAllocation(code, name, 0.0, 0, "", 0, 0.0, 0.0, 0, 0.0, ScenarioAllocationStatus.CREATED);
    }
}
