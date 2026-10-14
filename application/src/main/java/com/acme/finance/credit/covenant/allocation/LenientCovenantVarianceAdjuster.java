package com.acme.finance.credit.covenant.allocation;

/** One step of the lenient covenant variance calculation. */
public interface LenientCovenantVarianceAdjuster {
    String describe();

    double adjust(LenientCovenantVariance item, double value);
}
