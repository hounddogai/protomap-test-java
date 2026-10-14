package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledPerformanceObligationAdjustmentEngines {
    private ScheduledPerformanceObligationAdjustmentEngines() {}

    public static ScheduledPerformanceObligationAdjustmentEngine defaultScheduledPerformanceObligationAdjustmentEngine(Registry flags) {
        return new ScheduledPerformanceObligationAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledPerformanceObligationAdjustmentAdjuster(
                                flags,
                                "scheduled-performance-obligation-adjustment-global",
                                9.6),
                        new PercentScheduledPerformanceObligationAdjustmentAdjuster(12.4),
                        new CapScheduledPerformanceObligationAdjustmentAdjuster(5120.0),
                        new TieredScheduledPerformanceObligationAdjustmentAdjuster(
                                new ArrayList<>(List.of(722.0, 5765.0, 8208.0)),
                                new ArrayList<>(List.of(1.16, 0.84, 1.04))))),
                new ArrayList<>(),
                4.8,
                45804.7);
    }
}
