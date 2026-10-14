package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackValidationTargetEngines {
    private FallbackValidationTargetEngines() {}

    public static FallbackValidationTargetEngine defaultFallbackValidationTargetEngine(Registry flags) {
        return new FallbackValidationTargetEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackValidationTargetAdjuster(flags, "fallback-validation-target-scheduled", -8.7),
                        new MinimumFallbackValidationTargetAdjuster(23.2),
                        new PercentFallbackValidationTargetAdjuster(0.9),
                        new RoundingFallbackValidationTargetAdjuster(0.1),
                        new FallbackValidationTargetVersionOffsetAdjuster(0.76),
                        new TieredFallbackValidationTargetAdjuster(
                                new ArrayList<>(List.of(3483.0, 9278.0)),
                                new ArrayList<>(List.of(1.15, 1.15))))),
                new ArrayList<>(),
                2.0,
                81921.6);
    }
}
