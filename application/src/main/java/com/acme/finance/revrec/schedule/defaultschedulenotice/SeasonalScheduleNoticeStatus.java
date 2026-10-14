package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** Where a seasonal schedule notice is in its life cycle. */
public enum SeasonalScheduleNoticeStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalScheduleNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
