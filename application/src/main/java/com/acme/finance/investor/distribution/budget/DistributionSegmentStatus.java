package com.acme.finance.investor.distribution.budget;

/** Where a distribution segment is in its life cycle. */
public enum DistributionSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DistributionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
