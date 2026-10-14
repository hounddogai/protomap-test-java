package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.List;

/** A rule a manual liquidity schedule must pass. Check returns its problems, or none. */
public interface ManualLiquidityScheduleRule {
    List<String> check(ManualLiquiditySchedule item);
}
