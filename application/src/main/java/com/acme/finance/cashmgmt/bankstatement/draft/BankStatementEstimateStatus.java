package com.acme.finance.cashmgmt.bankstatement.draft;

/** Where a bank statement estimate is in its life cycle. */
public enum BankStatementEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
