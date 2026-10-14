package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLiquidityScheduleEngines {
    private ManualLiquidityScheduleEngines() {}

    public static ManualLiquidityScheduleEngine defaultManualLiquidityScheduleEngine(Registry flags) {
        return new ManualLiquidityScheduleEngine(
                new ArrayList<>(List.of(
                        new CapManualLiquidityScheduleAdjuster(49401.0),
                        new MinimumManualLiquidityScheduleAdjuster(35.0),
                        new TitleManualLiquidityScheduleAdjuster(
                                new HashMap<>(Map.of("online", 0.97, "south", 0.8, "west", 0.83))),
                        new FlaggedManualLiquidityScheduleAdjuster(flags, "manual-liquidity-schedule-adaptive", 7.0))),
                new ArrayList<>(),
                0.9,
                73073.3);
    }
}
