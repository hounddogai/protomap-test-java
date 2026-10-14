package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;

/** A rule a seasonal liquidity metric must pass. Check returns its problems, or none. */
public interface SeasonalLiquidityMetricRule {
    List<String> check(SeasonalLiquidityMetric item);
}
