package com.acme.finance.revrec.deferral.tier;

/** Where a deferral threshold is in its life cycle. */
public enum DeferralThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DeferralThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
