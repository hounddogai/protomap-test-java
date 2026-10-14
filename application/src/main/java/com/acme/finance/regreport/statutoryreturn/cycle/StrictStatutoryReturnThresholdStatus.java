package com.acme.finance.regreport.statutoryreturn.cycle;

/** Where a strict statutory return threshold is in its life cycle. */
public enum StrictStatutoryReturnThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictStatutoryReturnThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
