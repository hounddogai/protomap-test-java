package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationCycleEngines {
    private EliminationCycleEngines() {}

    public static EliminationCycleEngine defaultEliminationCycleEngine(Registry flags) {
        return new EliminationCycleEngine(
                new ArrayList<>(List.of(
                        new SourceEliminationCycleAdjuster(new HashMap<>(Map.of("retail", 0.98, "north", 0.85))),
                        new TieredEliminationCycleAdjuster(
                                new ArrayList<>(List.of(2008.0, 3518.0, 9125.0)),
                                new ArrayList<>(List.of(1.07, 0.93, 0.94))),
                        new RoundingEliminationCycleAdjuster(0.05),
                        new FlaggedEliminationCycleAdjuster(flags, "elimination-cycle-strict", 4.1))),
                new ArrayList<>(),
                4.6,
                8209.0);
    }
}
