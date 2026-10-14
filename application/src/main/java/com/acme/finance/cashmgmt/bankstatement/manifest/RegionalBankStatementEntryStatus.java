package com.acme.finance.cashmgmt.bankstatement.manifest;

/** Where a regional bank statement entry is in its life cycle. */
public enum RegionalBankStatementEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalBankStatementEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
