package com.acme.finance.closeops.consolidation.metric;

/** Where a strict consolidation profile is in its life cycle. */
public enum StrictConsolidationProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictConsolidationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
