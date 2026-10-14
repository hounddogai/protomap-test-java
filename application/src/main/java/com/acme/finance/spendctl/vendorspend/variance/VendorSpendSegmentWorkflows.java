package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendSegmentWorkflows {
    private VendorSpendSegmentWorkflows() {}

    public static VendorSpendSegmentWorkflow newVendorSpendSegmentWorkflow(VendorSpendSegmentStore store, Clock clock) {
        return new VendorSpendSegmentWorkflow(
                store,
                VendorSpendSegmentRules.defaultVendorSpendSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
