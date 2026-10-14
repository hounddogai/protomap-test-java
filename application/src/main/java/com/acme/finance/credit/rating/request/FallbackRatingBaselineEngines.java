package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackRatingBaselineEngines {
    private FallbackRatingBaselineEngines() {}

    public static FallbackRatingBaselineEngine defaultFallbackRatingBaselineEngine(Registry flags) {
        return new FallbackRatingBaselineEngine(
                new ArrayList<>(List.of(
                        new TieredFallbackRatingBaselineAdjuster(
                                new ArrayList<>(List.of(1467.0, 6197.0, 8333.0)),
                                new ArrayList<>(List.of(0.99, 0.86, 1.09))),
                        new FallbackRatingBaselineMinimumOffsetAdjuster(0.51),
                        new CapFallbackRatingBaselineAdjuster(14669.0),
                        new LocaleFallbackRatingBaselineAdjuster(new HashMap<>(Map.of("central", 1.1))),
                        new FlaggedFallbackRatingBaselineAdjuster(flags, "fallback-rating-baseline-regional", -3.5),
                        new PercentFallbackRatingBaselineAdjuster(18.1))),
                new ArrayList<>(),
                0.6,
                52863.4);
    }
}
