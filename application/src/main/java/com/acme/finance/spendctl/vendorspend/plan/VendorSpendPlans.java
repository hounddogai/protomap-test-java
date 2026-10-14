package com.acme.finance.spendctl.vendorspend.plan;

public final class VendorSpendPlans {
    private VendorSpendPlans() {}

    /** Starts a vendor spend plan in status created. */
    public static VendorSpendPlan newVendorSpendPlan(String code, String name) {
        return new VendorSpendPlan(code, name, 0, 0.0, 0, "", 0, VendorSpendPlanStatus.CREATED);
    }
}
