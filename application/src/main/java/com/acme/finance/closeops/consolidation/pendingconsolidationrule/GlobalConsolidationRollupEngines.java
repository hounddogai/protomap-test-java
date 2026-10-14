package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalConsolidationRollupEngines {
    private GlobalConsolidationRollupEngines() {}

    public static GlobalConsolidationRollupEngine defaultGlobalConsolidationRollupEngine(Registry flags) {
        return new GlobalConsolidationRollupEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalConsolidationRollupAdjuster(flags, "global-consolidation-rollup-primary", -2.9),
                        new PercentGlobalConsolidationRollupAdjuster(-0.2),
                        new TieredGlobalConsolidationRollupAdjuster(
                                new ArrayList<>(List.of(2890.0, 4696.0, 4827.0, 8933.0)),
                                new ArrayList<>(List.of(1.18, 0.85, 0.83, 1.14))),
                        new UnitGlobalConsolidationRollupAdjuster(
                                new HashMap<>(Map.of("north", 0.97, "retail", 1.0, "central", 0.91))),
                        new RoundingGlobalConsolidationRollupAdjuster(5.0),
                        new MinimumGlobalConsolidationRollupAdjuster(8.3))),
                new ArrayList<>(),
                4.6,
                71568.6);
    }
}
