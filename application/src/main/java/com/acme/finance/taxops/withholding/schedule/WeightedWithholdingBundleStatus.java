package com.acme.finance.taxops.withholding.schedule;

/** Where a weighted withholding bundle is in its life cycle. */
public enum WeightedWithholdingBundleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedWithholdingBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
