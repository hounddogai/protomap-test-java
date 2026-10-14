package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationManifestEngines {
    private PerformanceObligationManifestEngines() {}

    public static PerformanceObligationManifestEngine defaultPerformanceObligationManifestEngine(Registry flags) {
        return new PerformanceObligationManifestEngine(
                new ArrayList<>(List.of(
                        new RoundingPerformanceObligationManifestAdjuster(0.5),
                        new PerformanceObligationManifestFloorValueOffsetAdjuster(0.9),
                        new PercentPerformanceObligationManifestAdjuster(1.9),
                        new MinimumPerformanceObligationManifestAdjuster(26.2),
                        new FlaggedPerformanceObligationManifestAdjuster(
                                flags,
                                "performance-obligation-manifest-scheduled",
                                7.2),
                        new TieredPerformanceObligationManifestAdjuster(
                                new ArrayList<>(List.of(5426.0, 8933.0, 9185.0)),
                                new ArrayList<>(List.of(1.14, 0.91, 0.88))))),
                new ArrayList<>(),
                0.0,
                31517.9);
    }
}
