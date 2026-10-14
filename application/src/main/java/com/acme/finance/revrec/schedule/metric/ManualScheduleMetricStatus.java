package com.acme.finance.revrec.schedule.metric;

/** Where a manual schedule metric is in its life cycle. */
public enum ManualScheduleMetricStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualScheduleMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
