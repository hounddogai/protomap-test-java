package com.acme.finance.closeops.journal.tier;

/** Where a lenient journal tier is in its life cycle. */
public enum LenientJournalTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientJournalTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
