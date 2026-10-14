package com.acme.finance.leasing.lease.budget;

/** Where a primary lease budget is in its life cycle. */
public enum PrimaryLeaseBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryLeaseBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
