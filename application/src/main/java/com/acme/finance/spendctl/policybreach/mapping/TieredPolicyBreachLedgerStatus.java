package com.acme.finance.spendctl.policybreach.mapping;

/** Where a tiered policy breach ledger is in its life cycle. */
public enum TieredPolicyBreachLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredPolicyBreachLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
