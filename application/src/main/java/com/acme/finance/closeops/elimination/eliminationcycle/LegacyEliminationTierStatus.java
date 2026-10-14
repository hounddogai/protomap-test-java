package com.acme.finance.closeops.elimination.eliminationcycle;

/** Where a legacy elimination tier is in its life cycle. */
public enum LegacyEliminationTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyEliminationTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
