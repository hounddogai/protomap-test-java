package com.acme.finance.closeops.consolidation.metric;

/** Where a capped consolidation record is in its life cycle. */
public enum CappedConsolidationRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedConsolidationRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
