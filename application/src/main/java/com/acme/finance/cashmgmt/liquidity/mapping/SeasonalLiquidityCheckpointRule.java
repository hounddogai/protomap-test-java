package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;

/** A rule a seasonal liquidity checkpoint must pass. Check returns its problems, or none. */
public interface SeasonalLiquidityCheckpointRule {
    List<String> check(SeasonalLiquidityCheckpoint item);
}
