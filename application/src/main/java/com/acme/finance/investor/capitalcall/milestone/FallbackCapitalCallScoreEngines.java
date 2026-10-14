package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackCapitalCallScoreEngines {
    private FallbackCapitalCallScoreEngines() {}

    public static FallbackCapitalCallScoreEngine defaultFallbackCapitalCallScoreEngine(Registry flags) {
        return new FallbackCapitalCallScoreEngine(
                new ArrayList<>(List.of(
                        new CapFallbackCapitalCallScoreAdjuster(31713.0),
                        new TieredFallbackCapitalCallScoreAdjuster(
                                new ArrayList<>(List.of(1274.0, 2752.0, 7547.0)),
                                new ArrayList<>(List.of(0.9, 1.16, 1.05))),
                        new FlaggedFallbackCapitalCallScoreAdjuster(flags, "fallback-capital-call-score-strict", -0.8))),
                new ArrayList<>(),
                1.1,
                97841.6);
    }
}
