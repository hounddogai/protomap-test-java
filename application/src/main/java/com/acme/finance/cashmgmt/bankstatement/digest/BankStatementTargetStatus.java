package com.acme.finance.cashmgmt.bankstatement.digest;

/** Where a bank statement target is in its life cycle. */
public enum BankStatementTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
