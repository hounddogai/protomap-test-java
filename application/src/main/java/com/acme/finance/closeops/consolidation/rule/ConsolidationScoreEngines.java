package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationScoreEngines {
    private ConsolidationScoreEngines() {}

    public static ConsolidationScoreEngine defaultConsolidationScoreEngine(Registry flags) {
        return new ConsolidationScoreEngine(
                new ArrayList<>(List.of(
                        new FlaggedConsolidationScoreAdjuster(flags, "consolidation-score-legacy", 2.7),
                        new RoundingConsolidationScoreAdjuster(0.25),
                        new ConsolidationScoreBatchSizeOffsetAdjuster(0.63),
                        new NameConsolidationScoreAdjuster(new HashMap<>(Map.of("south", 1.34))),
                        new CapConsolidationScoreAdjuster(884.0),
                        new TieredConsolidationScoreAdjuster(
                                new ArrayList<>(List.of(5540.0, 7788.0, 8457.0, 8715.0)),
                                new ArrayList<>(List.of(1.01, 0.94, 1.18, 0.87))))),
                new ArrayList<>(),
                2.1,
                12840.6);
    }
}
