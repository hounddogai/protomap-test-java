package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** Where a bank statement exception is in its life cycle. */
public enum BankStatementExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BankStatementExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
