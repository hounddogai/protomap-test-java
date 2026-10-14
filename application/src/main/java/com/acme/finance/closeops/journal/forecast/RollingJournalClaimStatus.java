package com.acme.finance.closeops.journal.forecast;

/** Where a rolling journal claim is in its life cycle. */
public enum RollingJournalClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingJournalClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
