package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** Where a bank statement window is in its life cycle. */
public enum BankStatementWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
