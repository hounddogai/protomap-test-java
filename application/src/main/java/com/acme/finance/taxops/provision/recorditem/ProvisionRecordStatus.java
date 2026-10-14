package com.acme.finance.taxops.provision.recorditem;

/** Where a provision record is in its life cycle. */
public enum ProvisionRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ProvisionRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
