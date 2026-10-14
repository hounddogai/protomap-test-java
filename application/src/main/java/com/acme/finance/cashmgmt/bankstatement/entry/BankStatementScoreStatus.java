package com.acme.finance.cashmgmt.bankstatement.entry;

/** Where a bank statement score is in its life cycle. */
public enum BankStatementScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
