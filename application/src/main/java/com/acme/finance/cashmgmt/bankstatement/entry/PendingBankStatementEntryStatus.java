package com.acme.finance.cashmgmt.bankstatement.entry;

/** Where a pending bank statement entry is in its life cycle. */
public enum PendingBankStatementEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingBankStatementEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
