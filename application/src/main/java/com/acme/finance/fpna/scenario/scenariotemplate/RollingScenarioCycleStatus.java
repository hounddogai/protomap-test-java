package com.acme.finance.fpna.scenario.scenariotemplate;

/** Where a rolling scenario cycle is in its life cycle. */
public enum RollingScenarioCycleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingScenarioCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
