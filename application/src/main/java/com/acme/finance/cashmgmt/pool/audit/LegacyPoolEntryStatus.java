package com.acme.finance.cashmgmt.pool.audit;

/** Where a legacy pool entry is in its life cycle. */
public enum LegacyPoolEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyPoolEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
