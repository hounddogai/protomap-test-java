package com.acme.finance.cashmgmt.liquidity.request;

import java.util.List;

/** A rule a liquidity rollup must pass. Check returns its problems, or none. */
public interface LiquidityRollupRule {
    List<String> check(LiquidityRollup item);
}
