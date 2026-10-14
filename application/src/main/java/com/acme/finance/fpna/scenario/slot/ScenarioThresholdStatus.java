package com.acme.finance.fpna.scenario.slot;

/** Where a scenario threshold is in its life cycle. */
public enum ScenarioThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScenarioThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
