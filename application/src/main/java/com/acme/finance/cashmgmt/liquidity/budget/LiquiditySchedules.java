package com.acme.finance.cashmgmt.liquidity.budget;

public final class LiquiditySchedules {
    private LiquiditySchedules() {}

    /** Starts a liquidity schedule in status requested. */
    public static LiquiditySchedule newLiquiditySchedule(String code, String name) {
        return new LiquiditySchedule(code, name, 0, 0, "", LiquidityScheduleStatus.REQUESTED);
    }
}
