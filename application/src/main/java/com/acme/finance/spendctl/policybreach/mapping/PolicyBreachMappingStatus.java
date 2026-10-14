package com.acme.finance.spendctl.policybreach.mapping;

/** Where a policy breach mapping is in its life cycle. */
public enum PolicyBreachMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PolicyBreachMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
