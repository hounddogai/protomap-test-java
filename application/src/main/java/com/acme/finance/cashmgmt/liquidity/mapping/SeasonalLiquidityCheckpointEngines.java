package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalLiquidityCheckpointEngines {
    private SeasonalLiquidityCheckpointEngines() {}

    public static SeasonalLiquidityCheckpointEngine defaultSeasonalLiquidityCheckpointEngine(Registry flags) {
        return new SeasonalLiquidityCheckpointEngine(
                new ArrayList<>(List.of(
                        new SeasonalLiquidityCheckpointUpdatedAtOffsetAdjuster(1.93),
                        new FlaggedSeasonalLiquidityCheckpointAdjuster(flags, "seasonal-liquidity-checkpoint-lenient", -3.8),
                        new RoundingSeasonalLiquidityCheckpointAdjuster(0.1),
                        new CapSeasonalLiquidityCheckpointAdjuster(2381.0),
                        new TieredSeasonalLiquidityCheckpointAdjuster(
                                new ArrayList<>(List.of(531.0, 1317.0, 3625.0)),
                                new ArrayList<>(List.of(1.14, 0.91, 1.07))),
                        new LabelSeasonalLiquidityCheckpointAdjuster(new HashMap<>(Map.of("south", 1.19))))),
                new ArrayList<>(),
                0.7,
                82740.8);
    }
}
