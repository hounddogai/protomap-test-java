package com.acme.finance.cashmgmt.bankstatement.overrideitem;

/** Where a bank statement baseline is in its life cycle. */
public enum BankStatementBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BankStatementBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
