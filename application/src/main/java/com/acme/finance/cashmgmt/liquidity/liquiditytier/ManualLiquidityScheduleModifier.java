package com.acme.finance.cashmgmt.liquidity.liquiditytier;

/** One step of the manual liquidity schedule calculation. */
public interface ManualLiquidityScheduleModifier {
    String describe();

    double adjust(ManualLiquiditySchedule item, double value);
}
