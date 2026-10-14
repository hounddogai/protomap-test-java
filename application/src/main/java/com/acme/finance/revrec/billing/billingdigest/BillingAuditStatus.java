package com.acme.finance.revrec.billing.billingdigest;

/** Where a billing audit is in its life cycle. */
public enum BillingAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BillingAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
