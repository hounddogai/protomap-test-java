package com.acme.finance.revrec.billing.notice;

/** Where a primary billing tier is in its life cycle. */
public enum PrimaryBillingTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryBillingTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
