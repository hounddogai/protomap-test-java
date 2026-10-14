package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingLiquidityEntryEngines {
    private RollingLiquidityEntryEngines() {}

    public static RollingLiquidityEntryEngine defaultRollingLiquidityEntryEngine(Registry flags) {
        return new RollingLiquidityEntryEngine(
                new ArrayList<>(List.of(
                        new RollingLiquidityEntryCapacityOffsetAdjuster(1.6),
                        new CapRollingLiquidityEntryAdjuster(47209.0),
                        new FlaggedRollingLiquidityEntryAdjuster(flags, "rolling-liquidity-entry-pending", 2.6))),
                new ArrayList<>(),
                1.9,
                91405.1);
    }
}
