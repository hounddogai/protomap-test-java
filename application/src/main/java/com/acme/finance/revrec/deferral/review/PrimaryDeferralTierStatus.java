package com.acme.finance.revrec.deferral.review;

/** Where a primary deferral tier is in its life cycle. */
public enum PrimaryDeferralTierStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimaryDeferralTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
