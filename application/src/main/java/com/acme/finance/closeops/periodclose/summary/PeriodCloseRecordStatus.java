package com.acme.finance.closeops.periodclose.summary;

/** Where a period close record is in its life cycle. */
public enum PeriodCloseRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PeriodCloseRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
