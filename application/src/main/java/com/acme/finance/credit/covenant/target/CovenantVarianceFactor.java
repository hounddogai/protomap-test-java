package com.acme.finance.credit.covenant.target;

/** One step of the covenant variance calculation. */
public interface CovenantVarianceFactor {
    String describe();

    double adjust(CovenantVariance item, double value);
}
