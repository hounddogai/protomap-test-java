package com.acme.finance.fpna.allocation.variance;

/** Where a allocation variance is in its life cycle. */
public enum AllocationVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
