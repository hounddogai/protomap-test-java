package com.acme.finance.spendctl.policybreach.draft;

/** Where a manual policy breach override is in its life cycle. */
public enum ManualPolicyBreachOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualPolicyBreachOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
