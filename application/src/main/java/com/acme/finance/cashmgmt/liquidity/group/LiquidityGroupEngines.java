package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityGroupEngines {
    private LiquidityGroupEngines() {}

    public static LiquidityGroupEngine defaultLiquidityGroupEngine(Registry flags) {
        return new LiquidityGroupEngine(
                new ArrayList<>(List.of(
                        new TitleLiquidityGroupAdjuster(new HashMap<>(Map.of("central", 0.76, "north", 1.26))),
                        new LiquidityGroupLimitOffsetAdjuster(1.6),
                        new CapLiquidityGroupAdjuster(7156.0),
                        new TieredLiquidityGroupAdjuster(
                                new ArrayList<>(List.of(1800.0, 3359.0)),
                                new ArrayList<>(List.of(0.84, 0.96))),
                        new FlaggedLiquidityGroupAdjuster(flags, "liquidity-group-batched", 9.5),
                        new RoundingLiquidityGroupAdjuster(0.1))),
                new ArrayList<>(),
                1.1,
                45410.9);
    }
}
