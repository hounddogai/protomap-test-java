package com.acme.finance.taxops.nexus.threshold;

/** Where a nexus threshold is in its life cycle. */
public enum NexusThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    NexusThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
