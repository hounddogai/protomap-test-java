package com.acme.finance.fpna.allocation.overrideitem;

/** Where a allocation review is in its life cycle. */
public enum AllocationReviewStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
