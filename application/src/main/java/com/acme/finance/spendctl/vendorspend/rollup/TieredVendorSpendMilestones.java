package com.acme.finance.spendctl.vendorspend.rollup;

public final class TieredVendorSpendMilestones {
    private TieredVendorSpendMilestones() {}

    /** Starts a tiered vendor spend milestone in status proposed. */
    public static TieredVendorSpendMilestone newTieredVendorSpendMilestone(String code, String label) {
        return new TieredVendorSpendMilestone(
                code,
                label,
                "",
                "",
                "",
                0.0,
                0.0,
                0,
                0,
                0,
                TieredVendorSpendMilestoneStatus.PROPOSED);
    }
}
