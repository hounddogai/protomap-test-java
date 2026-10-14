package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedLiquidityVarianceEngines {
    private CappedLiquidityVarianceEngines() {}

    public static CappedLiquidityVarianceEngine defaultCappedLiquidityVarianceEngine(Registry flags) {
        return new CappedLiquidityVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentCappedLiquidityVarianceAdjuster(20.2),
                        new FlaggedCappedLiquidityVarianceAdjuster(flags, "capped-liquidity-variance-lenient", 2.5),
                        new LabelCappedLiquidityVarianceAdjuster(new HashMap<>(Map.of("north", 0.75))),
                        new RoundingCappedLiquidityVarianceAdjuster(0.25),
                        new MinimumCappedLiquidityVarianceAdjuster(31.8))),
                new ArrayList<>(),
                4.9,
                93426.5);
    }
}
