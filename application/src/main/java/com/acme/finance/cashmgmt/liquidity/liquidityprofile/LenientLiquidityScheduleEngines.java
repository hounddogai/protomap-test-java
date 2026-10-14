package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientLiquidityScheduleEngines {
    private LenientLiquidityScheduleEngines() {}

    public static LenientLiquidityScheduleEngine defaultLenientLiquidityScheduleEngine(Registry flags) {
        return new LenientLiquidityScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredLenientLiquidityScheduleAdjuster(
                                new ArrayList<>(List.of(42.0, 2720.0, 4340.0, 9751.0)),
                                new ArrayList<>(List.of(0.83, 0.97, 0.98, 1.08))),
                        new FlaggedLenientLiquidityScheduleAdjuster(flags, "lenient-liquidity-schedule-batched", -5.5),
                        new NameLenientLiquidityScheduleAdjuster(new HashMap<>(Map.of("south", 1.23))),
                        new PercentLenientLiquidityScheduleAdjuster(16.8),
                        new LenientLiquidityScheduleCeilingOffsetAdjuster(1.26))),
                new ArrayList<>(),
                4.9,
                91289.3);
    }
}
