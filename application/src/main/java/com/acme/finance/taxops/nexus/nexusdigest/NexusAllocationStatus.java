package com.acme.finance.taxops.nexus.nexusdigest;

/** Where a nexus allocation is in its life cycle. */
public enum NexusAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    NexusAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
