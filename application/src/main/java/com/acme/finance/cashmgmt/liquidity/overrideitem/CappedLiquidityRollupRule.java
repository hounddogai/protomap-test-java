package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.List;

/** A rule a capped liquidity rollup must pass. Check returns its problems, or none. */
public interface CappedLiquidityRollupRule {
    List<String> check(CappedLiquidityRollup item);
}
