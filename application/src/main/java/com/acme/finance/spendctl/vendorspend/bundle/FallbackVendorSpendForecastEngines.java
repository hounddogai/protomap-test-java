package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackVendorSpendForecastEngines {
    private FallbackVendorSpendForecastEngines() {}

    public static FallbackVendorSpendForecastEngine defaultFallbackVendorSpendForecastEngine(Registry flags) {
        return new FallbackVendorSpendForecastEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackVendorSpendForecastAdjuster(14.1),
                        new NameFallbackVendorSpendForecastAdjuster(
                                new HashMap<>(Map.of("east", 1.0, "central", 1.06, "north", 0.86))),
                        new FlaggedFallbackVendorSpendForecastAdjuster(flags, "fallback-vendor-spend-forecast-scheduled", -9.8),
                        new CapFallbackVendorSpendForecastAdjuster(11149.0),
                        new FallbackVendorSpendForecastVersionOffsetAdjuster(0.63))),
                new ArrayList<>(),
                2.8,
                15087.5);
    }
}
