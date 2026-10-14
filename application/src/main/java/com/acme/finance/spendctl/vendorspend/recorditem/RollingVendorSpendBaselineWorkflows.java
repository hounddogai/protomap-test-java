package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingVendorSpendBaselineWorkflows {
    private RollingVendorSpendBaselineWorkflows() {}

    public static RollingVendorSpendBaselineWorkflow newRollingVendorSpendBaselineWorkflow(RollingVendorSpendBaselineStore store, Clock clock) {
        return new RollingVendorSpendBaselineWorkflow(
                store,
                RollingVendorSpendBaselineRules.defaultRollingVendorSpendBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
