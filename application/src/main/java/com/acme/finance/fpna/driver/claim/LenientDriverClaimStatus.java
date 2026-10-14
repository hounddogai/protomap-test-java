package com.acme.finance.fpna.driver.claim;

/** Where a lenient driver claim is in its life cycle. */
public enum LenientDriverClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientDriverClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
