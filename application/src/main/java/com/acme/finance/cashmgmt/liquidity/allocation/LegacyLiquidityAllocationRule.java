package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;

/** A rule a legacy liquidity allocation must pass. Check returns its problems, or none. */
public interface LegacyLiquidityAllocationRule {
    List<String> check(LegacyLiquidityAllocation item);
}
