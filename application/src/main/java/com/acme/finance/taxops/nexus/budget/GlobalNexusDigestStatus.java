package com.acme.finance.taxops.nexus.budget;

/** Where a global nexus digest is in its life cycle. */
public enum GlobalNexusDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalNexusDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
