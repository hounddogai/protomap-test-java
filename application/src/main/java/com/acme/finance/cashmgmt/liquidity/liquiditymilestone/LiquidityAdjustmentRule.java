package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;

/** A rule a liquidity adjustment must pass. Check returns its problems, or none. */
public interface LiquidityAdjustmentRule {
    List<String> check(LiquidityAdjustment item);
}
