package com.acme.finance.fpna.variance.profile;

/** Where a adaptive variance profile is in its life cycle. */
public enum AdaptiveVarianceProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveVarianceProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
