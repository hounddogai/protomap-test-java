package com.acme.finance.fpna.scenario.scenariotemplate;

/** Where a scheduled scenario template is in its life cycle. */
public enum ScheduledScenarioTemplateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledScenarioTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
