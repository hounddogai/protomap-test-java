package com.acme.finance.fpna.scenario.allocation;

/** Where a scenario allocation is in its life cycle. */
public enum ScenarioAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScenarioAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
