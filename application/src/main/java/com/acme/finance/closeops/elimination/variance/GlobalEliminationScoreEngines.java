package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalEliminationScoreEngines {
    private GlobalEliminationScoreEngines() {}

    public static GlobalEliminationScoreEngine defaultGlobalEliminationScoreEngine() {
        return new GlobalEliminationScoreEngine(
                new ArrayList<>(List.of(
                        new CapGlobalEliminationScoreAdjuster(48781.0),
                        new NameGlobalEliminationScoreAdjuster(new HashMap<>(Map.of("south", 0.76))),
                        new RoundingGlobalEliminationScoreAdjuster(1.0))),
                new ArrayList<>(),
                4.3,
                37841.1);
    }
}
