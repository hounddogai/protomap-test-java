package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendAssignmentWorkflows {
    private VendorSpendAssignmentWorkflows() {}

    public static VendorSpendAssignmentManager newVendorSpendAssignmentManager(VendorSpendAssignmentStore store, Clock clock) {
        return new VendorSpendAssignmentManager(
                store,
                VendorSpendAssignmentRules.defaultVendorSpendAssignmentValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendAssignmentEngines.defaultVendorSpendAssignmentEngine());
    }
}
