package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.List;

/** A rule a liquidity allocation must pass. Check returns its problems, or none. */
public interface LiquidityAllocationRule {
    List<String> check(LiquidityAllocation item);
}
