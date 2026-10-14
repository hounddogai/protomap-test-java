package com.acme.finance.closeops.consolidation.consolidationtarget;

/** Where a consolidation budget is in its life cycle. */
public enum ConsolidationBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
