package com.acme.finance.fpna.scenario.ledger;

/** Where a scheduled scenario summary is in its life cycle. */
public enum ScheduledScenarioSummaryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledScenarioSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
