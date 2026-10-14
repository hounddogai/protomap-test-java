package com.acme.finance.cashmgmt.bankstatement.batch;

/** Where a fallback bank statement draft is in its life cycle. */
public enum FallbackBankStatementDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackBankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
