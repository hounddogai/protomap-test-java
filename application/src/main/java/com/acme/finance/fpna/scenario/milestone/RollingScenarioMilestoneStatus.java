package com.acme.finance.fpna.scenario.milestone;

/** Where a rolling scenario milestone is in its life cycle. */
public enum RollingScenarioMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingScenarioMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
