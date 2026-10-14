package com.acme.finance.credit.creditline.plan;

/** Where a credit line plan is in its life cycle. */
public enum CreditLinePlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CreditLinePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
