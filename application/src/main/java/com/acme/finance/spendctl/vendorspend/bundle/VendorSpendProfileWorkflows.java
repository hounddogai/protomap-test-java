package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VendorSpendProfileWorkflows {
    private VendorSpendProfileWorkflows() {}

    public static VendorSpendProfileCoordinator newVendorSpendProfileCoordinator(VendorSpendProfileStore store, Clock clock, Registry flags) {
        return new VendorSpendProfileCoordinator(
                store,
                VendorSpendProfileRules.defaultVendorSpendProfileValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendProfileEngines.defaultVendorSpendProfileEngine(flags));
    }
}
