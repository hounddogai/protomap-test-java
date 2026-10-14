package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackVendorSpendForecastWorkflows {
    private FallbackVendorSpendForecastWorkflows() {}

    public static FallbackVendorSpendForecastCoordinator newFallbackVendorSpendForecastCoordinator(FallbackVendorSpendForecastStore store, Clock clock, Registry flags) {
        return new FallbackVendorSpendForecastCoordinator(
                store,
                FallbackVendorSpendForecastRules.defaultFallbackVendorSpendForecastValidator(),
                clock,
                new ArrayList<>(),
                FallbackVendorSpendForecastEngines.defaultFallbackVendorSpendForecastEngine(flags));
    }
}
