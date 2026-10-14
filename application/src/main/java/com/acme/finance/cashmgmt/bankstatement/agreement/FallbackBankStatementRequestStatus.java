package com.acme.finance.cashmgmt.bankstatement.agreement;

/** Where a fallback bank statement request is in its life cycle. */
public enum FallbackBankStatementRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackBankStatementRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
