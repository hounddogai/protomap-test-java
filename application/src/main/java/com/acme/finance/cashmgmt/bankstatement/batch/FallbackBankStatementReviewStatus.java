package com.acme.finance.cashmgmt.bankstatement.batch;

/** Where a fallback bank statement review is in its life cycle. */
public enum FallbackBankStatementReviewStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackBankStatementReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
