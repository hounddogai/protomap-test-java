package com.acme.finance.credit.creditline.audit;

/** Where a credit line digest is in its life cycle. */
public enum CreditLineDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CreditLineDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
