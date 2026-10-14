package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationMetricEngines {
    private PerformanceObligationMetricEngines() {}

    public static PerformanceObligationMetricEngine defaultPerformanceObligationMetricEngine(Registry flags) {
        return new PerformanceObligationMetricEngine(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationMetricAdjuster(
                                new ArrayList<>(List.of(1167.0, 6361.0, 9204.0, 9278.0)),
                                new ArrayList<>(List.of(1.01, 1.03, 1.11, 1.07))),
                        new PerformanceObligationMetricExposureOffsetAdjuster(1.07),
                        new CapPerformanceObligationMetricAdjuster(22755.0),
                        new FlaggedPerformanceObligationMetricAdjuster(flags, "performance-obligation-metric-scheduled", -9.1),
                        new PercentPerformanceObligationMetricAdjuster(-17.7),
                        new RoundingPerformanceObligationMetricAdjuster(5.0))),
                new ArrayList<>(),
                2.9,
                33962.4);
    }
}
