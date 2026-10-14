package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendTierWorkflows {
    private VendorSpendTierWorkflows() {}

    public static VendorSpendTierService newVendorSpendTierService(VendorSpendTierStore store, Clock clock, Registry flags) {
        return new VendorSpendTierService(
                store,
                VendorSpendTierRules.defaultVendorSpendTierValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendTierEngines.defaultVendorSpendTierEngine(flags));
    }
}
