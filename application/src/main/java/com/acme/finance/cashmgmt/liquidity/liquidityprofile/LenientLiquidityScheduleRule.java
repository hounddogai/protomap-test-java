package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.List;

/** A rule a lenient liquidity schedule must pass. Check returns its problems, or none. */
public interface LenientLiquidityScheduleRule {
    List<String> check(LenientLiquiditySchedule item);
}
