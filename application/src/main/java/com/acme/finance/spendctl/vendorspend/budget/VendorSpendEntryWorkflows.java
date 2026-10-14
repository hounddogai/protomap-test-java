package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendEntryWorkflows {
    private VendorSpendEntryWorkflows() {}

    public static VendorSpendEntryService newVendorSpendEntryService(VendorSpendEntryStore store, Clock clock) {
        return new VendorSpendEntryService(
                store,
                VendorSpendEntryRules.defaultVendorSpendEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
