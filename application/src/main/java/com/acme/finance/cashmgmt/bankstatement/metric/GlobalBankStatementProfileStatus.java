package com.acme.finance.cashmgmt.bankstatement.metric;

/** Where a global bank statement profile is in its life cycle. */
public enum GlobalBankStatementProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalBankStatementProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
