package com.acme.finance.cashmgmt.bankstatement.digest;

/** Where a bank statement digest is in its life cycle. */
public enum BankStatementDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BankStatementDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
