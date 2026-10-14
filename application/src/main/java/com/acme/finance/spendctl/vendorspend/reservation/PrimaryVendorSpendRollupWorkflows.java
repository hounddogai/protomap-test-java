package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryVendorSpendRollupWorkflows {
    private PrimaryVendorSpendRollupWorkflows() {}

    public static PrimaryVendorSpendRollupWorkflow newPrimaryVendorSpendRollupWorkflow(PrimaryVendorSpendRollupStore store, Clock clock, Registry flags) {
        return new PrimaryVendorSpendRollupWorkflow(
                store,
                PrimaryVendorSpendRollupRules.defaultPrimaryVendorSpendRollupValidator(),
                clock,
                new ArrayList<>(),
                PrimaryVendorSpendRollupEngines.defaultPrimaryVendorSpendRollupEngine(flags));
    }
}
