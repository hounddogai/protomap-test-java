package com.acme.finance.cashmgmt.forecast.template;

/** Where a scheduled forecast group is in its life cycle. */
public enum ScheduledForecastGroupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledForecastGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
