package com.acme.finance.closeops.consolidation.consolidationrule;

/** Where a consolidation draft is in its life cycle. */
public enum ConsolidationDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
