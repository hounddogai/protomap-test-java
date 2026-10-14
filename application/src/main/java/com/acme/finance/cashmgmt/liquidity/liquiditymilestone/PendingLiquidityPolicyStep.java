package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** One step of the pending liquidity policy calculation. */
public interface PendingLiquidityPolicyStep {
    String describe();

    double adjust(PendingLiquidityPolicy item, double value);
}
