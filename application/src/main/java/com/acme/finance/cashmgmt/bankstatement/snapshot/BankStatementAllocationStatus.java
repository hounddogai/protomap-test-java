package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** Where a bank statement allocation is in its life cycle. */
public enum BankStatementAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
