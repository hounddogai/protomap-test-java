package com.acme.finance.closeops.consolidation.digest;

/** Where a consolidation preference is in its life cycle. */
public enum ConsolidationPreferenceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
