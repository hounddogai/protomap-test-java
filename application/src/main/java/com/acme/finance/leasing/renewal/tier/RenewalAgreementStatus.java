package com.acme.finance.leasing.renewal.tier;

/** Where a renewal agreement is in its life cycle. */
public enum RenewalAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RenewalAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
