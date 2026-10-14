package com.acme.finance.cashmgmt.liquidity.request;

import java.util.List;

/** A rule a liquidity metric must pass. Check returns its problems, or none. */
public interface LiquidityMetricRule {
    List<String> check(LiquidityMetric item);
}
