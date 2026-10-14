package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;

/** A rule a liquidity variance must pass. Check returns its problems, or none. */
public interface LiquidityVarianceRule {
    List<String> check(LiquidityVariance item);
}
