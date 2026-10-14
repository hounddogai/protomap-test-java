package com.acme.finance.cashmgmt.bankstatement.quota;

/** Where a default bank statement draft is in its life cycle. */
public enum DefaultBankStatementDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultBankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
