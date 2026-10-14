package com.acme.finance.revrec.schedule.rule;

/** Where a capped schedule summary is in its life cycle. */
public enum CappedScheduleSummaryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedScheduleSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
