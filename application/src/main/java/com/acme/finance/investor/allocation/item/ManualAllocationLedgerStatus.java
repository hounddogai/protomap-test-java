package com.acme.finance.investor.allocation.item;

/** Where a manual allocation ledger is in its life cycle. */
public enum ManualAllocationLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualAllocationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
