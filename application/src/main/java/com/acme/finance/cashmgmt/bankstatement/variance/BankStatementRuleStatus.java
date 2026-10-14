package com.acme.finance.cashmgmt.bankstatement.variance;

/** Where a bank statement rule is in its life cycle. */
public enum BankStatementRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BankStatementRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
