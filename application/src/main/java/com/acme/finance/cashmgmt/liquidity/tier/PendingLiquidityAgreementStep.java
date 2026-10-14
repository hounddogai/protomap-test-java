package com.acme.finance.cashmgmt.liquidity.tier;

/** One step of the pending liquidity agreement calculation. */
public interface PendingLiquidityAgreementStep {
    String describe();

    double adjust(PendingLiquidityAgreement item, double value);
}
