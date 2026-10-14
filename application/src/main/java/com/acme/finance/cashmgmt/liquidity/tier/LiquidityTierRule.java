package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.List;

/** A rule a liquidity tier must pass. Check returns its problems, or none. */
public interface LiquidityTierRule {
    List<String> check(LiquidityTier item);
}
