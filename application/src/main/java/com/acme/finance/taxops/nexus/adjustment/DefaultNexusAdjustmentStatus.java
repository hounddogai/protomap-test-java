package com.acme.finance.taxops.nexus.adjustment;

/** Where a default nexus adjustment is in its life cycle. */
public enum DefaultNexusAdjustmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DefaultNexusAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
