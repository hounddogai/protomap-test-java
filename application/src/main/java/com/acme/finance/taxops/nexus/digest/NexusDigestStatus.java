package com.acme.finance.taxops.nexus.digest;

/** Where a nexus digest is in its life cycle. */
public enum NexusDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    NexusDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
