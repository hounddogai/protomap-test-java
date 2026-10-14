package com.acme.finance.closeops.consolidation.consolidationprofile;

/** Where a consolidation tier is in its life cycle. */
public enum ConsolidationTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
