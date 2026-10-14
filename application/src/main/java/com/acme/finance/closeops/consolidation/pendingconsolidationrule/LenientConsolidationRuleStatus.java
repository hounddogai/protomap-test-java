package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

/** Where a lenient consolidation rule is in its life cycle. */
public enum LenientConsolidationRuleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientConsolidationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
