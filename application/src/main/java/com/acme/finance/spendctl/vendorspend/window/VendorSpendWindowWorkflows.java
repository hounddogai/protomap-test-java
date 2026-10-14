package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendWindowWorkflows {
    private VendorSpendWindowWorkflows() {}

    public static VendorSpendWindowService newVendorSpendWindowService(VendorSpendWindowStore store, Clock clock) {
        return new VendorSpendWindowService(
                store,
                VendorSpendWindowRules.defaultVendorSpendWindowValidator(),
                clock,
                new ArrayList<>(),
                VendorSpendWindowEngines.defaultVendorSpendWindowEngine());
    }
}
