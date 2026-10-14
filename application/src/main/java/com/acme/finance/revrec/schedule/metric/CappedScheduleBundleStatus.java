package com.acme.finance.revrec.schedule.metric;

/** Where a capped schedule bundle is in its life cycle. */
public enum CappedScheduleBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedScheduleBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
