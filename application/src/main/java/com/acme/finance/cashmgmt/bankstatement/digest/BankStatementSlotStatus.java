package com.acme.finance.cashmgmt.bankstatement.digest;

/** Where a bank statement slot is in its life cycle. */
public enum BankStatementSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
