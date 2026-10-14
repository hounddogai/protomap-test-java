package com.acme.finance.leasing.renewal.claim;

/** Where a renewal claim is in its life cycle. */
public enum RenewalClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RenewalClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
