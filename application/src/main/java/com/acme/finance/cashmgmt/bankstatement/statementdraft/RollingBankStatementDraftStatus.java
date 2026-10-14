package com.acme.finance.cashmgmt.bankstatement.statementdraft;

/** Where a rolling bank statement draft is in its life cycle. */
public enum RollingBankStatementDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingBankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
