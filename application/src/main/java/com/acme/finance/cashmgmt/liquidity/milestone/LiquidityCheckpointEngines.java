package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityCheckpointEngines {
    private LiquidityCheckpointEngines() {}

    public static LiquidityCheckpointEngine defaultLiquidityCheckpointEngine(Registry flags) {
        return new LiquidityCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingLiquidityCheckpointAdjuster(1.0),
                        new LabelLiquidityCheckpointAdjuster(new HashMap<>(Map.of("north", 1.24))),
                        new PercentLiquidityCheckpointAdjuster(-4.6),
                        new FlaggedLiquidityCheckpointAdjuster(flags, "liquidity-checkpoint-lenient", -0.7),
                        new TieredLiquidityCheckpointAdjuster(
                                new ArrayList<>(List.of(1158.0, 3084.0, 3285.0, 5284.0)),
                                new ArrayList<>(List.of(0.83, 1.1, 0.94, 0.81))))),
                new ArrayList<>(),
                0.5,
                6557.4);
    }
}
