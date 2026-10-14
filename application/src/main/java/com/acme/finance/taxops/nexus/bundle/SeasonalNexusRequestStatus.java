package com.acme.finance.taxops.nexus.bundle;

/** Where a seasonal nexus request is in its life cycle. */
public enum SeasonalNexusRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalNexusRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
