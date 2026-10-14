package com.acme.finance.spendctl.policybreach.mapping;

/** Where a primary policy breach ledger is in its life cycle. */
public enum PrimaryPolicyBreachLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryPolicyBreachLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
