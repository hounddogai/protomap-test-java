package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** Where a bank statement request is in its life cycle. */
public enum BankStatementRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
