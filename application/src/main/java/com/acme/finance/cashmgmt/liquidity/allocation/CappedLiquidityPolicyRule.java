package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;

/** A rule a capped liquidity policy must pass. Check returns its problems, or none. */
public interface CappedLiquidityPolicyRule {
    List<String> check(CappedLiquidityPolicy item);
}
