package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;

/** A rule a tiered liquidity score must pass. Check returns its problems, or none. */
public interface TieredLiquidityScoreRule {
    List<String> check(TieredLiquidityScore item);
}
