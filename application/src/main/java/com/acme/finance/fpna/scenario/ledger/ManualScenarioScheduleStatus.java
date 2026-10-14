package com.acme.finance.fpna.scenario.ledger;

/** Where a manual scenario schedule is in its life cycle. */
public enum ManualScenarioScheduleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualScenarioScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
