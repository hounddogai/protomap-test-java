package com.acme.finance.investor.distribution.estimate;

/** Where a seasonal distribution estimate is in its life cycle. */
public enum SeasonalDistributionEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalDistributionEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
