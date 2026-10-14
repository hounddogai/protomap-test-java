package com.acme.finance.credit.limitbreach.breachsnapshot;

/** Where a scheduled limit breach entry is in its life cycle. */
public enum ScheduledLimitBreachEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledLimitBreachEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
