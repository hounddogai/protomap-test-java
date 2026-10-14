package com.acme.finance.fpna.allocation.rollup;

/** Where a manual allocation override is in its life cycle. */
public enum ManualAllocationOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualAllocationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
