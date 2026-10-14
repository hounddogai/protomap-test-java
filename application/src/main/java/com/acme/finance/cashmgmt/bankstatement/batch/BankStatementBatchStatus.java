package com.acme.finance.cashmgmt.bankstatement.batch;

/** Where a bank statement batch is in its life cycle. */
public enum BankStatementBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
