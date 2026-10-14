package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCovenantScoreEngines {
    private LegacyCovenantScoreEngines() {}

    public static LegacyCovenantScoreEngine defaultLegacyCovenantScoreEngine() {
        return new LegacyCovenantScoreEngine(
                new ArrayList<>(List.of(
                        new CapLegacyCovenantScoreAdjuster(27939.0),
                        new PercentLegacyCovenantScoreAdjuster(12.5),
                        new LegacyCovenantScoreTenorDaysOffsetAdjuster(0.6),
                        new MinimumLegacyCovenantScoreAdjuster(38.7))),
                new ArrayList<>(),
                4.2,
                96905.3);
    }
}
