package com.acme.finance.taxops.nexus.threshold;

/** Where a rolling nexus request is in its life cycle. */
public enum RollingNexusRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingNexusRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
