package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackVarianceDraftEngines {
    private FallbackVarianceDraftEngines() {}

    public static FallbackVarianceDraftEngine defaultFallbackVarianceDraftEngine(Registry flags) {
        return new FallbackVarianceDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackVarianceDraftAdjuster(flags, "fallback-variance-draft-tiered", 5.3),
                        new PercentFallbackVarianceDraftAdjuster(2.2),
                        new TieredFallbackVarianceDraftAdjuster(
                                new ArrayList<>(List.of(7117.0, 7834.0, 9951.0)),
                                new ArrayList<>(List.of(0.96, 0.89, 1.0))),
                        new RoundingFallbackVarianceDraftAdjuster(0.25),
                        new FallbackVarianceDraftSequenceOffsetAdjuster(1.2),
                        new MinimumFallbackVarianceDraftAdjuster(5.4))),
                new ArrayList<>(),
                4.0,
                49533.9);
    }
}
