package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;

/** A rule a legacy liquidity threshold must pass. Check returns its problems, or none. */
public interface LegacyLiquidityThresholdRule {
    List<String> check(LegacyLiquidityThreshold item);
}
