package com.acme.finance.closeops.consolidation.target;

/** Where a consolidation manifest is in its life cycle. */
public enum ConsolidationManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
