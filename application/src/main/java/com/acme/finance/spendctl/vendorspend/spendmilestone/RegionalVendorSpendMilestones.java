package com.acme.finance.spendctl.vendorspend.spendmilestone;

public final class RegionalVendorSpendMilestones {
    private RegionalVendorSpendMilestones() {}

    /** Starts a regional vendor spend milestone in status requested. */
    public static RegionalVendorSpendMilestone newRegionalVendorSpendMilestone(String code, String name) {
        return new RegionalVendorSpendMilestone(
                code,
                name,
                0,
                false,
                0.0,
                RegionalVendorSpendMilestoneStatus.REQUESTED);
    }
}
