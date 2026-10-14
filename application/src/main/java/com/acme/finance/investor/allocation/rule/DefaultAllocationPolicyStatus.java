package com.acme.finance.investor.allocation.rule;

/** Where a default allocation policy is in its life cycle. */
public enum DefaultAllocationPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DefaultAllocationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
