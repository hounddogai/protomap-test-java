package com.acme.finance.cashmgmt.bankstatement.overrideitem;

/** Where a bank statement override is in its life cycle. */
public enum BankStatementOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BankStatementOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
