package com.acme.finance.cashmgmt.liquidity.target;

import java.util.List;

/** A rule a liquidity target must pass. Check returns its problems, or none. */
public interface LiquidityTargetRule {
    List<String> check(LiquidityTarget item);
}
