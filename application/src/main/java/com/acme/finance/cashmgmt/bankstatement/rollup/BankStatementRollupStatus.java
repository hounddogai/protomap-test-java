package com.acme.finance.cashmgmt.bankstatement.rollup;

/** Where a bank statement rollup is in its life cycle. */
public enum BankStatementRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
