package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryVendorSpendMilestoneWorkflows {
    private PrimaryVendorSpendMilestoneWorkflows() {}

    public static PrimaryVendorSpendMilestoneService newPrimaryVendorSpendMilestoneService(PrimaryVendorSpendMilestoneStore store, Clock clock) {
        return new PrimaryVendorSpendMilestoneService(
                store,
                PrimaryVendorSpendMilestoneRules.defaultPrimaryVendorSpendMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
