package com.acme.finance.closeops.reconciliation.rule;

/** Where a reconciliation rule is in its life cycle. */
public enum ReconciliationRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
