package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalVendorSpendThresholdWorkflows {
    private GlobalVendorSpendThresholdWorkflows() {}

    public static GlobalVendorSpendThresholdWorkflow newGlobalVendorSpendThresholdWorkflow(GlobalVendorSpendThresholdStore store, Clock clock, Registry flags) {
        return new GlobalVendorSpendThresholdWorkflow(
                store,
                GlobalVendorSpendThresholdRules.defaultGlobalVendorSpendThresholdValidator(),
                clock,
                new ArrayList<>(),
                GlobalVendorSpendThresholdEngines.defaultGlobalVendorSpendThresholdEngine(flags));
    }
}
