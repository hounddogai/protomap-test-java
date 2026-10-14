package com.acme.finance.spendctl.policybreach.audit;

/** Where a default policy breach group is in its life cycle. */
public enum DefaultPolicyBreachGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultPolicyBreachGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
