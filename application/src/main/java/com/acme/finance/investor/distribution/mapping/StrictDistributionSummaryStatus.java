package com.acme.finance.investor.distribution.mapping;

/** Where a strict distribution summary is in its life cycle. */
public enum StrictDistributionSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictDistributionSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
