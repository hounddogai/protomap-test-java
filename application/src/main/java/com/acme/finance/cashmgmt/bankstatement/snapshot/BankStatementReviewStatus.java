package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** Where a bank statement review is in its life cycle. */
public enum BankStatementReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BankStatementReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
