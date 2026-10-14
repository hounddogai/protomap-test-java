package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.HashMap;

public final class ManualLiquiditySchedules {
    private ManualLiquiditySchedules() {}

    /** Starts a manual liquidity schedule in status created. */
    public static ManualLiquiditySchedule newManualLiquiditySchedule(String code, String title) {
        return new ManualLiquiditySchedule(
                code,
                title,
                0.0,
                0,
                new HashMap<>(),
                0,
                "",
                0,
                ManualLiquidityScheduleStatus.CREATED);
    }
}
