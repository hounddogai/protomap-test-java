package com.acme.finance.fpna.variance.baseline;

/** Where a lenient variance milestone is in its life cycle. */
public enum LenientVarianceMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientVarianceMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
