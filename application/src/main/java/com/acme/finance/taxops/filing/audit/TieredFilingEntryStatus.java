package com.acme.finance.taxops.filing.audit;

/** Where a tiered filing entry is in its life cycle. */
public enum TieredFilingEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredFilingEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
