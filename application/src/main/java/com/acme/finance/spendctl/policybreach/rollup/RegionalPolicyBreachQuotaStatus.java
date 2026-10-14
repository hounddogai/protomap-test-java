package com.acme.finance.spendctl.policybreach.rollup;

/** Where a regional policy breach quota is in its life cycle. */
public enum RegionalPolicyBreachQuotaStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalPolicyBreachQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
