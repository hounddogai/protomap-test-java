package com.acme.finance.closeops.elimination.eliminationcycle;

/** Where a rolling elimination rollup is in its life cycle. */
public enum RollingEliminationRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingEliminationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
