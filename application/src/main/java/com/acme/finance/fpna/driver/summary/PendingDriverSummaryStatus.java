package com.acme.finance.fpna.driver.summary;

/** Where a pending driver summary is in its life cycle. */
public enum PendingDriverSummaryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingDriverSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
