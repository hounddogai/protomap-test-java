package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** Where a bank statement preference is in its life cycle. */
public enum BankStatementPreferenceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BankStatementPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
