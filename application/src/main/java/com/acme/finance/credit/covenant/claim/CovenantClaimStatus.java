package com.acme.finance.credit.covenant.claim;

/** Where a covenant claim is in its life cycle. */
public enum CovenantClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CovenantClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
