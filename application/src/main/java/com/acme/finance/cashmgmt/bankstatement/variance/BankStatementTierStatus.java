package com.acme.finance.cashmgmt.bankstatement.variance;

/** Where a bank statement tier is in its life cycle. */
public enum BankStatementTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BankStatementTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
