package com.acme.finance.closeops.journal.journalforecast;

/** Where a journal estimate is in its life cycle. */
public enum JournalEstimateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    JournalEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
