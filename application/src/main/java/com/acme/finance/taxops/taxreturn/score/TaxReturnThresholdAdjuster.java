package com.acme.finance.taxops.taxreturn.score;

/** One step of the tax return threshold calculation. */
public interface TaxReturnThresholdAdjuster {
    String describe();

    double adjust(TaxReturnThreshold item, double value);
}
