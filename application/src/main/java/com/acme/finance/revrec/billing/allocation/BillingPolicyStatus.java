package com.acme.finance.revrec.billing.allocation;

/** Where a billing policy is in its life cycle. */
public enum BillingPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BillingPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
