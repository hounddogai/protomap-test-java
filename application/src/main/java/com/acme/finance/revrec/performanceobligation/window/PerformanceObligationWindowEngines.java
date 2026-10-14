package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationWindowEngines {
    private PerformanceObligationWindowEngines() {}

    public static PerformanceObligationWindowEngine defaultPerformanceObligationWindowEngine(Registry flags) {
        return new PerformanceObligationWindowEngine(
                new ArrayList<>(List.of(
                        new PercentPerformanceObligationWindowAdjuster(-12.0),
                        new TieredPerformanceObligationWindowAdjuster(
                                new ArrayList<>(List.of(608.0, 2315.0, 6829.0, 9727.0)),
                                new ArrayList<>(List.of(0.93, 1.12, 0.89, 1.05))),
                        new FlaggedPerformanceObligationWindowAdjuster(flags, "performance-obligation-window-batched", -8.9),
                        new CapPerformanceObligationWindowAdjuster(16168.0),
                        new PerformanceObligationWindowCapacityOffsetAdjuster(0.44))),
                new ArrayList<>(),
                3.0,
                68796.3);
    }
}
