package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationEstimateEngines {
    private EliminationEstimateEngines() {}

    public static EliminationEstimateEngine defaultEliminationEstimateEngine() {
        return new EliminationEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingEliminationEstimateAdjuster(0.25),
                        new NameEliminationEstimateAdjuster(new HashMap<>(Map.of("central", 0.79))),
                        new EliminationEstimateScoreOffsetAdjuster(1.96))),
                new ArrayList<>(),
                1.7,
                47546.0);
    }
}
