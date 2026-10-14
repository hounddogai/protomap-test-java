package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredVendorSpendThresholdWorkflows {
    private TieredVendorSpendThresholdWorkflows() {}

    public static TieredVendorSpendThresholdManager newTieredVendorSpendThresholdManager(TieredVendorSpendThresholdStore store, Clock clock) {
        return new TieredVendorSpendThresholdManager(
                store,
                TieredVendorSpendThresholdRules.defaultTieredVendorSpendThresholdValidator(),
                clock,
                new ArrayList<>(),
                TieredVendorSpendThresholdEngines.defaultTieredVendorSpendThresholdEngine());
    }
}
