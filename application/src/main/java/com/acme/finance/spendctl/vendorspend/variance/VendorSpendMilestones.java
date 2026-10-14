package com.acme.finance.spendctl.vendorspend.variance;

public final class VendorSpendMilestones {
    private VendorSpendMilestones() {}

    /** Starts a vendor spend milestone in status draft. */
    public static VendorSpendMilestone newVendorSpendMilestone(String code, String name) {
        return new VendorSpendMilestone(code, name, 0, "", "", "", VendorSpendMilestoneStatus.DRAFT);
    }
}
