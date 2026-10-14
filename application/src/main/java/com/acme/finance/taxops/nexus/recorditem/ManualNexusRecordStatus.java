package com.acme.finance.taxops.nexus.recorditem;

/** Where a manual nexus record is in its life cycle. */
public enum ManualNexusRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualNexusRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
