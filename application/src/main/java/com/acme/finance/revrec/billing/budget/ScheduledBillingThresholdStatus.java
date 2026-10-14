package com.acme.finance.revrec.billing.budget;

/** Where a scheduled billing threshold is in its life cycle. */
public enum ScheduledBillingThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledBillingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
