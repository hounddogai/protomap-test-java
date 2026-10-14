package com.acme.finance.closeops.journal.mapping;

/** Where a journal bundle is in its life cycle. */
public enum JournalBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    JournalBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
