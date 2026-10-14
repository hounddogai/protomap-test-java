package com.acme.finance.closeops.consolidation.consolidationrule;

/** Where a strict consolidation rule is in its life cycle. */
public enum StrictConsolidationRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictConsolidationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
