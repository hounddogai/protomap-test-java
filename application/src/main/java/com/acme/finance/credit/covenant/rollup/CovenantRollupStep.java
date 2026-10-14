package com.acme.finance.credit.covenant.rollup;

/** One step of the covenant rollup calculation. */
public interface CovenantRollupStep {
    String describe();

    double adjust(CovenantRollup item, double value);
}
