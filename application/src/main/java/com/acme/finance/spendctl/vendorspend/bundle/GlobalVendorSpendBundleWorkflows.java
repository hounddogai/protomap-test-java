package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalVendorSpendBundleWorkflows {
    private GlobalVendorSpendBundleWorkflows() {}

    public static GlobalVendorSpendBundleWorkflow newGlobalVendorSpendBundleWorkflow(GlobalVendorSpendBundleStore store, Clock clock, Registry flags) {
        return new GlobalVendorSpendBundleWorkflow(
                store,
                GlobalVendorSpendBundleRules.defaultGlobalVendorSpendBundleValidator(),
                clock,
                new ArrayList<>(),
                GlobalVendorSpendBundleEngines.defaultGlobalVendorSpendBundleEngine(flags));
    }
}
