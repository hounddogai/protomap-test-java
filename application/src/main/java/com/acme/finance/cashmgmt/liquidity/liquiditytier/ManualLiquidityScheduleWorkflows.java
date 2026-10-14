package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualLiquidityScheduleWorkflows {
    private ManualLiquidityScheduleWorkflows() {}

    public static ManualLiquidityScheduleService newManualLiquidityScheduleService(ManualLiquidityScheduleStore store, Clock clock, Registry flags) {
        return new ManualLiquidityScheduleService(
                store,
                ManualLiquidityScheduleRules.defaultManualLiquidityScheduleValidator(),
                clock,
                new ArrayList<>(),
                ManualLiquidityScheduleEngines.defaultManualLiquidityScheduleEngine(flags));
    }
}
