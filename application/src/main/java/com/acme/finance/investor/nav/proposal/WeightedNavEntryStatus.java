package com.acme.finance.investor.nav.proposal;

/** Where a weighted nav entry is in its life cycle. */
public enum WeightedNavEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedNavEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
