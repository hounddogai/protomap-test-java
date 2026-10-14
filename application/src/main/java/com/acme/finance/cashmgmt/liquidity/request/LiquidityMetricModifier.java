package com.acme.finance.cashmgmt.liquidity.request;

/** One step of the liquidity metric calculation. */
public interface LiquidityMetricModifier {
    String describe();

    double adjust(LiquidityMetric item, double value);
}
