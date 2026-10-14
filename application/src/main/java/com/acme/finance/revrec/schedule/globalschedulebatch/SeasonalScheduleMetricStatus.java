package com.acme.finance.revrec.schedule.globalschedulebatch;

/** Where a seasonal schedule metric is in its life cycle. */
public enum SeasonalScheduleMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalScheduleMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
