package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LiquidityCycleEngines {
    private LiquidityCycleEngines() {}

    public static LiquidityCycleEngine defaultLiquidityCycleEngine(Registry flags) {
        return new LiquidityCycleEngine(
                new ArrayList<>(List.of(
                        new CapLiquidityCycleAdjuster(41009.0),
                        new RoundingLiquidityCycleAdjuster(0.1),
                        new FlaggedLiquidityCycleAdjuster(flags, "liquidity-cycle-regional", -6.2))),
                new ArrayList<>(),
                0.6,
                12500.7);
    }
}
