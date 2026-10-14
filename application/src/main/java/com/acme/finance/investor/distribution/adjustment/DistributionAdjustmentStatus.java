package com.acme.finance.investor.distribution.adjustment;

/** Where a distribution adjustment is in its life cycle. */
public enum DistributionAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DistributionAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
