package com.acme.finance.cashmgmt.bankstatement.statementclaim;

/** Where a strict bank statement claim is in its life cycle. */
public enum StrictBankStatementClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictBankStatementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
