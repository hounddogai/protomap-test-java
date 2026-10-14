package com.acme.finance.fpna.scenario.mapping;

/** Where a scenario batch is in its life cycle. */
public enum ScenarioBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScenarioBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
