package com.acme.finance.spendctl.vendorspend.milestone;

public final class LenientVendorSpendMilestones {
    private LenientVendorSpendMilestones() {}

    /** Starts a lenient vendor spend milestone in status created. */
    public static LenientVendorSpendMilestone newLenientVendorSpendMilestone(String code, String name) {
        return new LenientVendorSpendMilestone(
                code,
                name,
                0,
                "",
                0.0,
                0.0,
                0,
                0.0,
                "",
                LenientVendorSpendMilestoneStatus.CREATED);
    }
}
