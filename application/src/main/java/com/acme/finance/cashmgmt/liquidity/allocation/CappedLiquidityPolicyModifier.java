package com.acme.finance.cashmgmt.liquidity.allocation;

/** One step of the capped liquidity policy calculation. */
public interface CappedLiquidityPolicyModifier {
    String describe();

    double adjust(CappedLiquidityPolicy item, double value);
}
