package com.acme.finance.fpna.scenario.schedule;

/** Where a legacy scenario schedule is in its life cycle. */
public enum LegacyScenarioScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyScenarioScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
