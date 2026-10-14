package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** Where a bank statement snapshot is in its life cycle. */
public enum BankStatementSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BankStatementSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
