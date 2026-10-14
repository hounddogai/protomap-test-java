package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendAllocationWorkflows {
    private VendorSpendAllocationWorkflows() {}

    public static VendorSpendAllocationWorkflow newVendorSpendAllocationWorkflow(VendorSpendAllocationStore store, Clock clock) {
        return new VendorSpendAllocationWorkflow(
                store,
                VendorSpendAllocationRules.defaultVendorSpendAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
