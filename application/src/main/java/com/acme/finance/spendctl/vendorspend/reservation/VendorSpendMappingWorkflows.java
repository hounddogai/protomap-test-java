package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendMappingWorkflows {
    private VendorSpendMappingWorkflows() {}

    public static VendorSpendMappingWorkflow newVendorSpendMappingWorkflow(VendorSpendMappingStore store, Clock clock) {
        return new VendorSpendMappingWorkflow(
                store,
                VendorSpendMappingRules.defaultVendorSpendMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
