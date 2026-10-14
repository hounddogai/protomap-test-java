package com.acme.finance.taxops.nexus.overrideitem;

/** Where a nexus override is in its life cycle. */
public enum NexusOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    NexusOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
