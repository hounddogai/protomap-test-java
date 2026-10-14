package com.acme.finance.leasing.lease.preference;

/** Where a lease rule is in its life cycle. */
public enum LeaseRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LeaseRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
