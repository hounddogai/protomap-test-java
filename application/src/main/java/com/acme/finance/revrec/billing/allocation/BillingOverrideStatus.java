package com.acme.finance.revrec.billing.allocation;

/** Where a billing override is in its life cycle. */
public enum BillingOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BillingOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
