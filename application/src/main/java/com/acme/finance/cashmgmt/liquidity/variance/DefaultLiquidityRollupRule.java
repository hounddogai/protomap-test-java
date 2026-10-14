package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;

/** A rule a default liquidity rollup must pass. Check returns its problems, or none. */
public interface DefaultLiquidityRollupRule {
    List<String> check(DefaultLiquidityRollup item);
}
