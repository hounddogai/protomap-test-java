package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationCheckpointEngines {
    private PerformanceObligationCheckpointEngines() {}

    public static PerformanceObligationCheckpointEngine defaultPerformanceObligationCheckpointEngine(Registry flags) {
        return new PerformanceObligationCheckpointEngine(
                new ArrayList<>(List.of(
                        new MinimumPerformanceObligationCheckpointAdjuster(23.8),
                        new CapPerformanceObligationCheckpointAdjuster(20038.0),
                        new RoundingPerformanceObligationCheckpointAdjuster(5.0),
                        new FlaggedPerformanceObligationCheckpointAdjuster(
                                flags,
                                "performance-obligation-checkpoint-manual",
                                -4.0))),
                new ArrayList<>(),
                0.0,
                2865.1);
    }
}
