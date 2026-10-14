package com.acme.finance.fpna.scenario.claim;

/** Where a legacy scenario request is in its life cycle. */
public enum LegacyScenarioRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyScenarioRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
