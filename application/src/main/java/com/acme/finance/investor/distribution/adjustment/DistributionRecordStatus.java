package com.acme.finance.investor.distribution.adjustment;

/** Where a distribution record is in its life cycle. */
public enum DistributionRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DistributionRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
