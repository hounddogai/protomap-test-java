package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** Where a tiered sweep claim is in its life cycle. */
public enum TieredSweepClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TieredSweepClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
