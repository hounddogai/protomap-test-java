package com.acme.finance.cashmgmt.liquidity.quota;

/** One step of the liquidity quota calculation. */
public interface LiquidityQuotaFactor {
    String describe();

    double adjust(LiquidityQuota item, double value);
}
