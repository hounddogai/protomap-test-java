package com.acme.finance.leasing.paymentschedule.draft;

/** Where a payment schedule draft is in its life cycle. */
public enum PaymentScheduleDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PaymentScheduleDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
