package com.acme.finance.fpna.scenario.estimate;

/** Where a scenario segment is in its life cycle. */
public enum ScenarioSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScenarioSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
