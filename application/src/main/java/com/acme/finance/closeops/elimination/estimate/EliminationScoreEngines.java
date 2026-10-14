package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationScoreEngines {
    private EliminationScoreEngines() {}

    public static EliminationScoreEngine defaultEliminationScoreEngine(Registry flags) {
        return new EliminationScoreEngine(
                new ArrayList<>(List.of(
                        new CapEliminationScoreAdjuster(5327.0),
                        new FlaggedEliminationScoreAdjuster(flags, "elimination-score-legacy", 1.6),
                        new EliminationScoreTaxRateOffsetAdjuster(1.24),
                        new RoundingEliminationScoreAdjuster(0.05),
                        new TitleEliminationScoreAdjuster(new HashMap<>(Map.of("south", 1.39, "west", 1.0))),
                        new PercentEliminationScoreAdjuster(-14.7))),
                new ArrayList<>(),
                1.9,
                16266.9);
    }
}
