package com.acme.finance.fpna.scenario.template;

/** Where a scenario schedule is in its life cycle. */
public enum ScenarioScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScenarioScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
