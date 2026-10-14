package com.acme.finance.revrec.schedule.notice;

/** Where a adaptive schedule plan is in its life cycle. */
public enum AdaptiveSchedulePlanStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveSchedulePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
