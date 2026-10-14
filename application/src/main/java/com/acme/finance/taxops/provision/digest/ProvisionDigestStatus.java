package com.acme.finance.taxops.provision.digest;

/** Where a provision digest is in its life cycle. */
public enum ProvisionDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ProvisionDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
