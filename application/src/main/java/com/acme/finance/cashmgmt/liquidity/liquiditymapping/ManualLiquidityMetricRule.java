package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;

/** A rule a manual liquidity metric must pass. Check returns its problems, or none. */
public interface ManualLiquidityMetricRule {
    List<String> check(ManualLiquidityMetric item);
}
