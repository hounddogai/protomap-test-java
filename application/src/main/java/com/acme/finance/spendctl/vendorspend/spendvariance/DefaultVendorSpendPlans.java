package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;

public final class DefaultVendorSpendPlans {
    private DefaultVendorSpendPlans() {}

    /** Starts a default vendor spend plan in status new. */
    public static DefaultVendorSpendPlan newDefaultVendorSpendPlan(String code, String title) {
        return new DefaultVendorSpendPlan(code, title, "", 0.0, new ArrayList<>(), DefaultVendorSpendPlanStatus.NEW);
    }
}
