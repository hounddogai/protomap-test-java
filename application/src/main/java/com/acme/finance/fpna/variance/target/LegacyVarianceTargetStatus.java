package com.acme.finance.fpna.variance.target;

/** Where a legacy variance target is in its life cycle. */
public enum LegacyVarianceTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyVarianceTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
