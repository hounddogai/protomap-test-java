package com.acme.finance.leasing.lease.leasepreference;

/** Where a lease policy is in its life cycle. */
public enum LeasePolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LeasePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
