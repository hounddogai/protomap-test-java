package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** Where a regional vendor spend milestone is in its life cycle. */
public enum RegionalVendorSpendMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalVendorSpendMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
