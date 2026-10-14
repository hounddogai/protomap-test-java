package com.acme.finance.investor.allocation.window;

/** Where a legacy allocation exception is in its life cycle. */
public enum LegacyAllocationExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyAllocationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
