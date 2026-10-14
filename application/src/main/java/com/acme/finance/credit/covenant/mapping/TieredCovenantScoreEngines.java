package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public final class TieredCovenantScoreEngines {
    private TieredCovenantScoreEngines() {}

    public static TieredCovenantScoreEngine defaultTieredCovenantScoreEngine() {
        return new TieredCovenantScoreEngine(
                new ArrayList<>(List.of(
                        new PercentTieredCovenantScoreAdjuster(6.6),
                        new TieredCovenantScoreSequenceOffsetAdjuster(0.91),
                        new CapTieredCovenantScoreAdjuster(49865.0))),
                new ArrayList<>(),
                1.5,
                60128.8);
    }
}
