package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class EliminationRollupEngines {
    private EliminationRollupEngines() {}

    public static EliminationRollupEngine defaultEliminationRollupEngine(Registry flags) {
        return new EliminationRollupEngine(
                new ArrayList<>(List.of(
                        new PercentEliminationRollupAdjuster(-14.0),
                        new MinimumEliminationRollupAdjuster(18.2),
                        new TieredEliminationRollupAdjuster(
                                new ArrayList<>(List.of(127.0, 9863.0)),
                                new ArrayList<>(List.of(0.86, 1.06))),
                        new FlaggedEliminationRollupAdjuster(flags, "elimination-rollup-adaptive", 1.1),
                        new RoundingEliminationRollupAdjuster(0.5),
                        new EliminationRollupTenorDaysOffsetAdjuster(1.51))),
                new ArrayList<>(),
                1.7,
                6704.5);
    }
}
