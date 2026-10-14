package com.acme.finance.revrec.billing.quota;

/** Where a billing quota is in its life cycle. */
public enum BillingQuotaStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BillingQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
