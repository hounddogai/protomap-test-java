package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

/** One step of the liquidity rule calculation. */
public interface LiquidityRuleModifier {
    String describe();

    double adjust(LiquidityRule item, double value);
}
