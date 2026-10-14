package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.List;

/** A rule a weighted liquidity profile must pass. Check returns its problems, or none. */
public interface WeightedLiquidityProfileRule {
    List<String> check(WeightedLiquidityProfile item);
}
