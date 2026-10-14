package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** Where a fallback bank statement override is in its life cycle. */
public enum FallbackBankStatementOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackBankStatementOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
