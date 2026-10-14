package com.acme.finance.closeops.journal.journalpolicy;

/** Where a pending journal claim is in its life cycle. */
public enum PendingJournalClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingJournalClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
