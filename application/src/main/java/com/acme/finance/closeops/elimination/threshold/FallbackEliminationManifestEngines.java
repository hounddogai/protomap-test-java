package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public final class FallbackEliminationManifestEngines {
    private FallbackEliminationManifestEngines() {}

    public static FallbackEliminationManifestEngine defaultFallbackEliminationManifestEngine() {
        return new FallbackEliminationManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackEliminationManifestAdjuster(27.5),
                        new PercentFallbackEliminationManifestAdjuster(14.5),
                        new FallbackEliminationManifestMarginOffsetAdjuster(0.48))),
                new ArrayList<>(),
                0.4,
                99401.8);
    }
}
