package com.acme.finance.fpna.scenario.mapping;

/** Where a scenario mapping is in its life cycle. */
public enum ScenarioMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScenarioMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
