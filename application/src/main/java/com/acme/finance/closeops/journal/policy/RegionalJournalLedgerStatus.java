package com.acme.finance.closeops.journal.policy;

/** Where a regional journal ledger is in its life cycle. */
public enum RegionalJournalLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalJournalLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
