package com.acme.finance.cashmgmt.bankstatement.draft;

/** Where a bank statement notice is in its life cycle. */
public enum BankStatementNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BankStatementNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
