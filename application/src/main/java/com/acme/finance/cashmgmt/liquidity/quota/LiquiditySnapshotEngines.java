package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LiquiditySnapshotEngines {
    private LiquiditySnapshotEngines() {}

    public static LiquiditySnapshotEngine defaultLiquiditySnapshotEngine(Registry flags) {
        return new LiquiditySnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumLiquiditySnapshotAdjuster(9.8),
                        new FlaggedLiquiditySnapshotAdjuster(flags, "liquidity-snapshot-regional", -0.7),
                        new CapLiquiditySnapshotAdjuster(15110.0))),
                new ArrayList<>(),
                0.6,
                12551.2);
    }
}
