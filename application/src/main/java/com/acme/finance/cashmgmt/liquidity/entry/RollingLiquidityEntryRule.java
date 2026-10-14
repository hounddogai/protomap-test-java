package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;

/** A rule a rolling liquidity entry must pass. Check returns its problems, or none. */
public interface RollingLiquidityEntryRule {
    List<String> check(RollingLiquidityEntry item);
}
