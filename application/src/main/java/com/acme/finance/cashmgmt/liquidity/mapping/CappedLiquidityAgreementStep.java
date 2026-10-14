package com.acme.finance.cashmgmt.liquidity.mapping;

/** One step of the capped liquidity agreement calculation. */
public interface CappedLiquidityAgreementStep {
    String describe();

    double adjust(CappedLiquidityAgreement item, double value);
}
