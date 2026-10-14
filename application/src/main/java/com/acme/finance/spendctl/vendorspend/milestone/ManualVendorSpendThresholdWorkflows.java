package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualVendorSpendThresholdWorkflows {
    private ManualVendorSpendThresholdWorkflows() {}

    public static ManualVendorSpendThresholdDesk newManualVendorSpendThresholdDesk(ManualVendorSpendThresholdStore store, Clock clock) {
        return new ManualVendorSpendThresholdDesk(
                store,
                ManualVendorSpendThresholdRules.defaultManualVendorSpendThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
