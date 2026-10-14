package com.acme.finance.spendctl.vendorspend.variance;

/** Where a vendor spend milestone is in its life cycle. */
public enum VendorSpendMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    VendorSpendMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
