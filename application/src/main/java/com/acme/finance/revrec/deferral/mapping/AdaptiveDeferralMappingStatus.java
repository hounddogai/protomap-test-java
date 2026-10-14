package com.acme.finance.revrec.deferral.mapping;

/** Where a adaptive deferral mapping is in its life cycle. */
public enum AdaptiveDeferralMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveDeferralMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
