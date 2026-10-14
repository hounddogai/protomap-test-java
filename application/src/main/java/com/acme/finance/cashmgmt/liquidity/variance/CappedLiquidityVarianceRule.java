package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;

/** A rule a capped liquidity variance must pass. Check returns its problems, or none. */
public interface CappedLiquidityVarianceRule {
    List<String> check(CappedLiquidityVariance item);
}
