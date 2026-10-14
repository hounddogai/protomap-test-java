package com.acme.finance.credit.covenant.rollup;

/** One step of the covenant tier calculation. */
public interface CovenantTierStep {
    String describe();

    double adjust(CovenantTier item, double value);
}
