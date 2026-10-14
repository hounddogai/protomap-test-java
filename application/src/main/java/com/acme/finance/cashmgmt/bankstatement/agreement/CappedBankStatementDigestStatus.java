package com.acme.finance.cashmgmt.bankstatement.agreement;

/** Where a capped bank statement digest is in its life cycle. */
public enum CappedBankStatementDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedBankStatementDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
