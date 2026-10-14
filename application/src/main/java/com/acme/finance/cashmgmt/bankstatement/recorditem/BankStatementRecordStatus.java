package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** Where a bank statement record is in its life cycle. */
public enum BankStatementRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
