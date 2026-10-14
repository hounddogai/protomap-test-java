package com.acme.finance.closeops.consolidation.segment;

/** Where a tiered consolidation proposal is in its life cycle. */
public enum TieredConsolidationProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredConsolidationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
