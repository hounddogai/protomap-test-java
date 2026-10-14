package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

/** One step of the lenient liquidity schedule calculation. */
public interface LenientLiquidityScheduleModifier {
    String describe();

    double adjust(LenientLiquiditySchedule item, double value);
}
