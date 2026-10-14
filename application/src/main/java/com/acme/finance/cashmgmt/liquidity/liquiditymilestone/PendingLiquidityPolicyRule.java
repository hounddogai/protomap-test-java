package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;

/** A rule a pending liquidity policy must pass. Check returns its problems, or none. */
public interface PendingLiquidityPolicyRule {
    List<String> check(PendingLiquidityPolicy item);
}
