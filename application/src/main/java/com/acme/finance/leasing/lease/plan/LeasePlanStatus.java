package com.acme.finance.leasing.lease.plan;

/** Where a lease plan is in its life cycle. */
public enum LeasePlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LeasePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
