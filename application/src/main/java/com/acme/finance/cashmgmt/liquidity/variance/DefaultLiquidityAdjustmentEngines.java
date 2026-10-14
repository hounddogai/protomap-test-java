package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultLiquidityAdjustmentEngines {
    private DefaultLiquidityAdjustmentEngines() {}

    public static DefaultLiquidityAdjustmentEngine defaultDefaultLiquidityAdjustmentEngine(Registry flags) {
        return new DefaultLiquidityAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedDefaultLiquidityAdjustmentAdjuster(flags, "default-liquidity-adjustment-manual", 2.8),
                        new TitleDefaultLiquidityAdjustmentAdjuster(new HashMap<>(Map.of("retail", 0.82))),
                        new DefaultLiquidityAdjustmentAttemptsOffsetAdjuster(1.55),
                        new PercentDefaultLiquidityAdjustmentAdjuster(9.7))),
                new ArrayList<>(),
                4.8,
                28824.9);
    }
}
