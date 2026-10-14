package com.acme.finance.taxops.provision.request;

/** Where a fallback provision record is in its life cycle. */
public enum FallbackProvisionRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackProvisionRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
