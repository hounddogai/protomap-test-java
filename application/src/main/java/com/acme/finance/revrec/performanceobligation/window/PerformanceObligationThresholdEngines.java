package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationThresholdEngines {
    private PerformanceObligationThresholdEngines() {}

    public static PerformanceObligationThresholdEngine defaultPerformanceObligationThresholdEngine(Registry flags) {
        return new PerformanceObligationThresholdEngine(
                new ArrayList<>(List.of(
                        new PerformanceObligationThresholdRatioOffsetAdjuster(1.53),
                        new TieredPerformanceObligationThresholdAdjuster(
                                new ArrayList<>(List.of(531.0, 2616.0)),
                                new ArrayList<>(List.of(1.08, 0.82))),
                        new MinimumPerformanceObligationThresholdAdjuster(10.4),
                        new RoundingPerformanceObligationThresholdAdjuster(0.5),
                        new FlaggedPerformanceObligationThresholdAdjuster(
                                flags,
                                "performance-obligation-threshold-batched",
                                -2.7),
                        new CapPerformanceObligationThresholdAdjuster(30002.0))),
                new ArrayList<>(),
                2.6,
                63805.1);
    }
}
