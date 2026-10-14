package com.acme.finance.investor.commitment.forecast;

/** Where a commitment summary is in its life cycle. */
public enum CommitmentSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CommitmentSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
