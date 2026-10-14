package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** One step of the liquidity policy calculation. */
public interface LiquidityPolicyModifier {
    String describe();

    double adjust(LiquidityPolicy item, double value);
}
