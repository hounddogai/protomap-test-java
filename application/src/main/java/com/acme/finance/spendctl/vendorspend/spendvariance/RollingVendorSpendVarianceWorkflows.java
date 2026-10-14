package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingVendorSpendVarianceWorkflows {
    private RollingVendorSpendVarianceWorkflows() {}

    public static RollingVendorSpendVarianceCoordinator newRollingVendorSpendVarianceCoordinator(RollingVendorSpendVarianceStore store, Clock clock, Registry flags) {
        return new RollingVendorSpendVarianceCoordinator(
                store,
                RollingVendorSpendVarianceRules.defaultRollingVendorSpendVarianceValidator(),
                clock,
                new ArrayList<>(),
                RollingVendorSpendVarianceEngines.defaultRollingVendorSpendVarianceEngine(flags));
    }
}
