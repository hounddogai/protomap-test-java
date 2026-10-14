package com.acme.finance.revrec.billing.template;

/** Where a pending billing template is in its life cycle. */
public enum PendingBillingTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingBillingTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
