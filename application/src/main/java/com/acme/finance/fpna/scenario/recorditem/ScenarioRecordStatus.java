package com.acme.finance.fpna.scenario.recorditem;

/** Where a scenario record is in its life cycle. */
public enum ScenarioRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScenarioRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
