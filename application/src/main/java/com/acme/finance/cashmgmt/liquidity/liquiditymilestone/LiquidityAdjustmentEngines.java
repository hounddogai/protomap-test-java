package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityAdjustmentEngines {
    private LiquidityAdjustmentEngines() {}

    public static LiquidityAdjustmentEngine defaultLiquidityAdjustmentEngine(Registry flags) {
        return new LiquidityAdjustmentEngine(
                new ArrayList<>(List.of(
                        new TieredLiquidityAdjustmentAdjuster(
                                new ArrayList<>(List.of(2193.0, 6790.0)),
                                new ArrayList<>(List.of(1.17, 0.93))),
                        new RoundingLiquidityAdjustmentAdjuster(0.5),
                        new LabelLiquidityAdjustmentAdjuster(new HashMap<>(Map.of("east", 0.88))),
                        new CapLiquidityAdjustmentAdjuster(18245.0),
                        new FlaggedLiquidityAdjustmentAdjuster(flags, "liquidity-adjustment-pending", -0.5))),
                new ArrayList<>(),
                2.5,
                89168.8);
    }
}
