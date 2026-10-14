package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackAllocationForecastEngines {
    private FallbackAllocationForecastEngines() {}

    public static FallbackAllocationForecastEngine defaultFallbackAllocationForecastEngine(Registry flags) {
        return new FallbackAllocationForecastEngine(
                new ArrayList<>(List.of(
                        new CapFallbackAllocationForecastAdjuster(24732.0),
                        new MinimumFallbackAllocationForecastAdjuster(12.8),
                        new RoundingFallbackAllocationForecastAdjuster(0.25),
                        new FlaggedFallbackAllocationForecastAdjuster(flags, "fallback-allocation-forecast-batched", 9.5),
                        new PercentFallbackAllocationForecastAdjuster(-20.9),
                        new RegionFallbackAllocationForecastAdjuster(new HashMap<>(Map.of("online", 1.06))))),
                new ArrayList<>(),
                3.2,
                89471.8);
    }
}
