package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendMilestoneWorkflows {
    private VendorSpendMilestoneWorkflows() {}

    public static VendorSpendMilestoneManager newVendorSpendMilestoneManager(VendorSpendMilestoneStore store, Clock clock, Registry flags) {
        return new VendorSpendMilestoneManager(
                store,
                VendorSpendMilestoneRules.defaultVendorSpendMilestoneValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendMilestoneEngines.defaultVendorSpendMilestoneEngine(flags));
    }
}
