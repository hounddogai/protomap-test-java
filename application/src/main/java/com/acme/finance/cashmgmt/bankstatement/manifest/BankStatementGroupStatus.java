package com.acme.finance.cashmgmt.bankstatement.manifest;

/** Where a bank statement group is in its life cycle. */
public enum BankStatementGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
