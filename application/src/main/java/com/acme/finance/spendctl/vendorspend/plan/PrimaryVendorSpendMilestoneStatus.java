package com.acme.finance.spendctl.vendorspend.plan;

/** Where a primary vendor spend milestone is in its life cycle. */
public enum PrimaryVendorSpendMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryVendorSpendMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
