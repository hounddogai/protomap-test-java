package com.acme.finance.revrec.billing.billingdigest;

/** Where a manual billing policy is in its life cycle. */
public enum ManualBillingPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualBillingPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
