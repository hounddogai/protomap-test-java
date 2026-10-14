package com.acme.finance.fpna.scenario.estimate;

/** Where a regional scenario schedule is in its life cycle. */
public enum RegionalScenarioScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalScenarioScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
