package com.acme.finance.fpna.scenario.forecast;

/** Where a adaptive scenario schedule is in its life cycle. */
public enum AdaptiveScenarioScheduleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveScenarioScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
