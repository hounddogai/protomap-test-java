package com.acme.finance.revrec.schedule.segment;

/** Where a schedule segment is in its life cycle. */
public enum ScheduleSegmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduleSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
