package com.acme.finance.taxops.filing.filingclaim;

/** Where a rolling filing claim is in its life cycle. */
public enum RollingFilingClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingFilingClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
