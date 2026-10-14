package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** Where a manual bank statement draft is in its life cycle. */
public enum ManualBankStatementDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualBankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
