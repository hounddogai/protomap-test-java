package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendGroupWorkflows {
    private VendorSpendGroupWorkflows() {}

    public static VendorSpendGroupWorkflow newVendorSpendGroupWorkflow(VendorSpendGroupStore store, Clock clock) {
        return new VendorSpendGroupWorkflow(
                store,
                VendorSpendGroupRules.defaultVendorSpendGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
