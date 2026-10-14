package com.acme.finance.fpna.allocation.profile;

/** Where a allocation rollup is in its life cycle. */
public enum AllocationRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
