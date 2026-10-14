package com.acme.finance.credit.limitbreach.checkpoint;

/** Where a rolling limit breach override is in its life cycle. */
public enum RollingLimitBreachOverrideStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingLimitBreachOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
