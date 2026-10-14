package com.acme.finance.credit.rating.cycle;

/** Where a scheduled rating summary is in its life cycle. */
public enum ScheduledRatingSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledRatingSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
