package com.acme.finance.cashmgmt.pool.allocation;

/** Where a pool entry is in its life cycle. */
public enum PoolEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PoolEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
