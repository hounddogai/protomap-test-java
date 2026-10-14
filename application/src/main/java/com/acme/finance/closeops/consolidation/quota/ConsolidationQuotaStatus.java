package com.acme.finance.closeops.consolidation.quota;

/** Where a consolidation quota is in its life cycle. */
public enum ConsolidationQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ConsolidationQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
