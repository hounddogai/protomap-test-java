package com.acme.finance.closeops.consolidation.rule;

/** Where a consolidation rule is in its life cycle. */
public enum ConsolidationRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ConsolidationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
