package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendAdjustmentWorkflows {
    private VendorSpendAdjustmentWorkflows() {}

    public static VendorSpendAdjustmentManager newVendorSpendAdjustmentManager(VendorSpendAdjustmentStore store, Clock clock, Registry flags) {
        return new VendorSpendAdjustmentManager(
                store,
                VendorSpendAdjustmentRules.defaultVendorSpendAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendAdjustmentEngines.defaultVendorSpendAdjustmentEngine(flags));
    }
}
