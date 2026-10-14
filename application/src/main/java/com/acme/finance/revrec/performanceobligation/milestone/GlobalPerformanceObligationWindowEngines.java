package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationWindowEngines {
    private GlobalPerformanceObligationWindowEngines() {}

    public static GlobalPerformanceObligationWindowEngine defaultGlobalPerformanceObligationWindowEngine(Registry flags) {
        return new GlobalPerformanceObligationWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalPerformanceObligationWindowAdjuster(
                                flags,
                                "global-performance-obligation-window-batched",
                                1.4),
                        new PercentGlobalPerformanceObligationWindowAdjuster(13.3),
                        new MinimumGlobalPerformanceObligationWindowAdjuster(14.0))),
                new ArrayList<>(),
                1.9,
                67021.1);
    }
}
