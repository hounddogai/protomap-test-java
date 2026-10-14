package com.acme.finance.closeops.consolidation.consolidationrule;

/** Where a consolidation record is in its life cycle. */
public enum ConsolidationRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
