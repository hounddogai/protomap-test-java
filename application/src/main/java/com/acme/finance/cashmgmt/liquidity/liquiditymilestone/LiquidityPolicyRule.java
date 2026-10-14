package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;

/** A rule a liquidity policy must pass. Check returns its problems, or none. */
public interface LiquidityPolicyRule {
    List<String> check(LiquidityPolicy item);
}
