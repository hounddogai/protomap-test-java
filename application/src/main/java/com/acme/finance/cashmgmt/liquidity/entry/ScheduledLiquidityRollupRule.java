package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;

/** A rule a scheduled liquidity rollup must pass. Check returns its problems, or none. */
public interface ScheduledLiquidityRollupRule {
    List<String> check(ScheduledLiquidityRollup item);
}
