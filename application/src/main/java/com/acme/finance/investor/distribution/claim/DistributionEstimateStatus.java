package com.acme.finance.investor.distribution.claim;

/** Where a distribution estimate is in its life cycle. */
public enum DistributionEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DistributionEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
