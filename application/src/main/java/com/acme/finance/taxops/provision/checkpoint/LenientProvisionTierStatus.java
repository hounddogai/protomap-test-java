package com.acme.finance.taxops.provision.checkpoint;

/** Where a lenient provision tier is in its life cycle. */
public enum LenientProvisionTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientProvisionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
