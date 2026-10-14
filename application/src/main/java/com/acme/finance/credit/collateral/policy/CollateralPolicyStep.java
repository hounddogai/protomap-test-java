package com.acme.finance.credit.collateral.policy;

/** One step of the collateral policy calculation. */
public interface CollateralPolicyStep {
    String describe();

    double adjust(CollateralPolicy item, double value);
}
