package com.acme.finance.fpna.driver.driveragreement;

/** Where a lenient driver digest is in its life cycle. */
public enum LenientDriverDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientDriverDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
