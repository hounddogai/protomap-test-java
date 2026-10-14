package com.acme.finance.cashmgmt.forecast.plan;

/** Where a regional forecast milestone is in its life cycle. */
public enum RegionalForecastMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalForecastMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
