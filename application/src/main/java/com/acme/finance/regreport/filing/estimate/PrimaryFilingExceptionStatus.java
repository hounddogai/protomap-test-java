package com.acme.finance.regreport.filing.estimate;

/** Where a primary filing exception is in its life cycle. */
public enum PrimaryFilingExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryFilingExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
