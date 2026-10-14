package com.acme.finance.cashmgmt.bankstatement.quota;

/** Where a regional bank statement review is in its life cycle. */
public enum RegionalBankStatementReviewStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalBankStatementReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
