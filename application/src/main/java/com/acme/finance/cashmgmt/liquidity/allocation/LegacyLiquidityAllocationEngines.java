package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyLiquidityAllocationEngines {
    private LegacyLiquidityAllocationEngines() {}

    public static LegacyLiquidityAllocationEngine defaultLegacyLiquidityAllocationEngine(Registry flags) {
        return new LegacyLiquidityAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyLiquidityAllocationAdjuster(-6.2),
                        new FlaggedLegacyLiquidityAllocationAdjuster(flags, "legacy-liquidity-allocation-regional", 4.2),
                        new TitleLegacyLiquidityAllocationAdjuster(new HashMap<>(Map.of("north", 0.78, "central", 0.8))),
                        new TieredLegacyLiquidityAllocationAdjuster(
                                new ArrayList<>(List.of(5010.0, 9427.0, 9967.0)),
                                new ArrayList<>(List.of(0.85, 0.87, 0.81))))),
                new ArrayList<>(),
                4.9,
                5450.5);
    }
}
