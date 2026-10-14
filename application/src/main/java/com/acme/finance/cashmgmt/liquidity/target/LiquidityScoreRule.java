package com.acme.finance.cashmgmt.liquidity.target;

import java.util.List;

/** A rule a liquidity score must pass. Check returns its problems, or none. */
public interface LiquidityScoreRule {
    List<String> check(LiquidityScore item);
}
