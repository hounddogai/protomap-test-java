package com.acme.finance.regreport.filing.metric;

/** Where a scheduled filing ledger is in its life cycle. */
public enum ScheduledFilingLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledFilingLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
