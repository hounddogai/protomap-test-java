package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VendorSpendBundleWorkflows {
    private VendorSpendBundleWorkflows() {}

    public static VendorSpendBundleDesk newVendorSpendBundleDesk(VendorSpendBundleStore store, Clock clock) {
        return new VendorSpendBundleDesk(
                store,
                VendorSpendBundleRules.defaultVendorSpendBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
