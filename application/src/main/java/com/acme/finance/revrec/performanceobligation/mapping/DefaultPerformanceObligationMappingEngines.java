package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPerformanceObligationMappingEngines {
    private DefaultPerformanceObligationMappingEngines() {}

    public static DefaultPerformanceObligationMappingEngine defaultDefaultPerformanceObligationMappingEngine() {
        return new DefaultPerformanceObligationMappingEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultPerformanceObligationMappingAdjuster(0.05),
                        new CapDefaultPerformanceObligationMappingAdjuster(43123.0),
                        new TieredDefaultPerformanceObligationMappingAdjuster(
                                new ArrayList<>(List.of(518.0, 2241.0, 5760.0)),
                                new ArrayList<>(List.of(1.05, 1.02, 0.87))),
                        new PercentDefaultPerformanceObligationMappingAdjuster(-23.0),
                        new MinimumDefaultPerformanceObligationMappingAdjuster(18.5))),
                new ArrayList<>(),
                2.6,
                27169.0);
    }
}
