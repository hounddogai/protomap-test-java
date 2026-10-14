package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** Where a default vendor spend group is in its life cycle. */
public enum DefaultVendorSpendGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultVendorSpendGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
