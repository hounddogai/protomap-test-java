package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public final class LenientLiquiditySchedules {
    private LenientLiquiditySchedules() {}

    /** Starts a lenient liquidity schedule in status proposed. */
    public static LenientLiquiditySchedule newLenientLiquiditySchedule(String code, String name) {
        return new LenientLiquiditySchedule(
                code,
                name,
                "",
                0,
                0.0,
                "",
                0.0,
                0.0,
                LenientLiquidityScheduleStatus.PROPOSED);
    }
}
