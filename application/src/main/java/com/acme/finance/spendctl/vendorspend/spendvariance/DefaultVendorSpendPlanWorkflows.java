package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultVendorSpendPlanWorkflows {
    private DefaultVendorSpendPlanWorkflows() {}

    public static DefaultVendorSpendPlanService newDefaultVendorSpendPlanService(DefaultVendorSpendPlanStore store, Clock clock) {
        return new DefaultVendorSpendPlanService(
                store,
                DefaultVendorSpendPlanRules.defaultDefaultVendorSpendPlanValidator(),
                clock,
                new ArrayList<>(),
                DefaultVendorSpendPlanEngines.defaultDefaultVendorSpendPlanEngine());
    }
}
