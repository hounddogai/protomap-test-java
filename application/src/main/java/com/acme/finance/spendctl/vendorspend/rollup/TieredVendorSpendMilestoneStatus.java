package com.acme.finance.spendctl.vendorspend.rollup;

/** Where a tiered vendor spend milestone is in its life cycle. */
public enum TieredVendorSpendMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredVendorSpendMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
