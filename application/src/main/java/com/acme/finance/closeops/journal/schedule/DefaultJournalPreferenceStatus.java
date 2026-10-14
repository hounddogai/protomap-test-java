package com.acme.finance.closeops.journal.schedule;

/** Where a default journal preference is in its life cycle. */
public enum DefaultJournalPreferenceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultJournalPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
