package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;

/** A rule a default liquidity adjustment must pass. Check returns its problems, or none. */
public interface DefaultLiquidityAdjustmentRule {
    List<String> check(DefaultLiquidityAdjustment item);
}
