package com.acme.finance.closeops.consolidation.plan;

/** Where a consolidation plan is in its life cycle. */
public enum ConsolidationPlanStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
