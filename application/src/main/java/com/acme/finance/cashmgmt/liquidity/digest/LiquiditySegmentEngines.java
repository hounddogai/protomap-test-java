package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LiquiditySegmentEngines {
    private LiquiditySegmentEngines() {}

    public static LiquiditySegmentEngine defaultLiquiditySegmentEngine(Registry flags) {
        return new LiquiditySegmentEngine(
                new ArrayList<>(List.of(
                        new LiquiditySegmentQuantityOffsetAdjuster(0.17),
                        new FlaggedLiquiditySegmentAdjuster(flags, "liquidity-segment-seasonal", 1.1),
                        new CapLiquiditySegmentAdjuster(23821.0),
                        new RoundingLiquiditySegmentAdjuster(0.25))),
                new ArrayList<>(),
                2.9,
                35830.4);
    }
}
