package com.acme.finance.taxops.filing.claim;

/** Where a filing claim is in its life cycle. */
public enum FilingClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FilingClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
