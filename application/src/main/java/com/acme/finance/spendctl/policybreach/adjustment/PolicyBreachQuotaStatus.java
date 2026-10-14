package com.acme.finance.spendctl.policybreach.adjustment;

/** Where a policy breach quota is in its life cycle. */
public enum PolicyBreachQuotaStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PolicyBreachQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
