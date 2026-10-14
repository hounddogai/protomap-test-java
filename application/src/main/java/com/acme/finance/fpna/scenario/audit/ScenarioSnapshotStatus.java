package com.acme.finance.fpna.scenario.audit;

/** Where a scenario snapshot is in its life cycle. */
public enum ScenarioSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScenarioSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
