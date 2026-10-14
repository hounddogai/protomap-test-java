package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.List;

/** A rule a liquidity schedule must pass. Check returns its problems, or none. */
public interface LiquidityScheduleRule {
    List<String> check(LiquiditySchedule item);
}
