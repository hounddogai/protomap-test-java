package com.acme.finance.cashmgmt.liquidity.group;

/** One step of the liquidity group calculation. */
public interface LiquidityGroupModifier {
    String describe();

    double adjust(LiquidityGroup item, double value);
}
