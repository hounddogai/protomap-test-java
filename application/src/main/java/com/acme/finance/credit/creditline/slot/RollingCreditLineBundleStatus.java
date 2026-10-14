package com.acme.finance.credit.creditline.slot;

/** Where a rolling credit line bundle is in its life cycle. */
public enum RollingCreditLineBundleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingCreditLineBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
