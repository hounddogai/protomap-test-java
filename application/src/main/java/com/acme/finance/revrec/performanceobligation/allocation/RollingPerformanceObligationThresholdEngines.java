package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingPerformanceObligationThresholdEngines {
    private RollingPerformanceObligationThresholdEngines() {}

    public static RollingPerformanceObligationThresholdEngine defaultRollingPerformanceObligationThresholdEngine(Registry flags) {
        return new RollingPerformanceObligationThresholdEngine(
                new ArrayList<>(List.of(
                        new RollingPerformanceObligationThresholdDiscountOffsetAdjuster(0.76),
                        new PercentRollingPerformanceObligationThresholdAdjuster(4.8),
                        new LabelRollingPerformanceObligationThresholdAdjuster(
                                new HashMap<>(Map.of("online", 1.04, "west", 0.99))),
                        new FlaggedRollingPerformanceObligationThresholdAdjuster(
                                flags,
                                "rolling-performance-obligation-threshold-tiered",
                                -9.4),
                        new TieredRollingPerformanceObligationThresholdAdjuster(
                                new ArrayList<>(List.of(1751.0, 4012.0, 4967.0, 6870.0)),
                                new ArrayList<>(List.of(1.0, 0.93, 0.94, 1.12))))),
                new ArrayList<>(),
                0.8,
                24247.6);
    }
}
