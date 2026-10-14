package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendRollupWorkflows {
    private VendorSpendRollupWorkflows() {}

    public static VendorSpendRollupDesk newVendorSpendRollupDesk(VendorSpendRollupStore store, Clock clock) {
        return new VendorSpendRollupDesk(
                store,
                VendorSpendRollupRules.defaultVendorSpendRollupValidator(),
                clock,
                new ArrayList<>());
    }
}
