package com.acme.finance.closeops.periodclose.recorditem;

/** Where a seasonal period close record is in its life cycle. */
public enum SeasonalPeriodCloseRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalPeriodCloseRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
