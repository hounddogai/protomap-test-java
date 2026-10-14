package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendSlotWorkflows {
    private VendorSpendSlotWorkflows() {}

    public static VendorSpendSlotCoordinator newVendorSpendSlotCoordinator(VendorSpendSlotStore store, Clock clock, Registry flags) {
        return new VendorSpendSlotCoordinator(
                store,
                VendorSpendSlotRules.defaultVendorSpendSlotValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendSlotEngines.defaultVendorSpendSlotEngine(flags));
    }
}
