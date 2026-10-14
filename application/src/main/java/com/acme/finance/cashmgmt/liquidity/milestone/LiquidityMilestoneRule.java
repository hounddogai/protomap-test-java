package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.List;

/** A rule a liquidity milestone must pass. Check returns its problems, or none. */
public interface LiquidityMilestoneRule {
    List<String> check(LiquidityMilestone item);
}
