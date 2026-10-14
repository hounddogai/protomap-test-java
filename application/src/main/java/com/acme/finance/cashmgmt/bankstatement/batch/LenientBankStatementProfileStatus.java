package com.acme.finance.cashmgmt.bankstatement.batch;

/** Where a lenient bank statement profile is in its life cycle. */
public enum LenientBankStatementProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientBankStatementProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
