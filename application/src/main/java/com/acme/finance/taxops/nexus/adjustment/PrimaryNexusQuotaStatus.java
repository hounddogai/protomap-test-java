package com.acme.finance.taxops.nexus.adjustment;

/** Where a primary nexus quota is in its life cycle. */
public enum PrimaryNexusQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryNexusQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
