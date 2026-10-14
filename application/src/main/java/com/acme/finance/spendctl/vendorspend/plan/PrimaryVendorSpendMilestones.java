package com.acme.finance.spendctl.vendorspend.plan;

public final class PrimaryVendorSpendMilestones {
    private PrimaryVendorSpendMilestones() {}

    /** Starts a primary vendor spend milestone in status proposed. */
    public static PrimaryVendorSpendMilestone newPrimaryVendorSpendMilestone(String code, String label) {
        return new PrimaryVendorSpendMilestone(
                code,
                label,
                0,
                "",
                "",
                0.0,
                0,
                "",
                0,
                0.0,
                0,
                PrimaryVendorSpendMilestoneStatus.PROPOSED);
    }
}
