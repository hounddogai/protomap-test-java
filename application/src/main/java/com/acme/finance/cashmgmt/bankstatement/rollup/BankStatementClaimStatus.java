package com.acme.finance.cashmgmt.bankstatement.rollup;

/** Where a bank statement claim is in its life cycle. */
public enum BankStatementClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BankStatementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
