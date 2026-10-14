package com.acme.finance.closeops.consolidation.cycle;

/** Where a scheduled consolidation quota is in its life cycle. */
public enum ScheduledConsolidationQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledConsolidationQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
