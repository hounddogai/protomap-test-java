package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualVendorSpendVarianceWorkflows {
    private ManualVendorSpendVarianceWorkflows() {}

    public static ManualVendorSpendVarianceDesk newManualVendorSpendVarianceDesk(ManualVendorSpendVarianceStore store, Clock clock) {
        return new ManualVendorSpendVarianceDesk(
                store,
                ManualVendorSpendVarianceRules.defaultManualVendorSpendVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
