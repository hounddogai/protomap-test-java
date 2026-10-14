package com.acme.finance.fpna.scenario.slot;

/** Where a scenario cycle is in its life cycle. */
public enum ScenarioCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScenarioCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
