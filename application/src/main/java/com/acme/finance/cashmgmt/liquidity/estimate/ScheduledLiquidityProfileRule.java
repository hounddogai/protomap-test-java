package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;

/** A rule a scheduled liquidity profile must pass. Check returns its problems, or none. */
public interface ScheduledLiquidityProfileRule {
    List<String> check(ScheduledLiquidityProfile item);
}
