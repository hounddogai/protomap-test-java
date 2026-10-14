package com.acme.finance.revrec.deferral.tier;

/** Where a capped deferral tier is in its life cycle. */
public enum CappedDeferralTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedDeferralTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
