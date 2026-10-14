package com.acme.finance.fpna.scenario.allocation;

/** Where a primary scenario audit is in its life cycle. */
public enum PrimaryScenarioAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryScenarioAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
