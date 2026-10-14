package com.acme.finance.regreport.statutoryreturn.variance;

/** One step of the tiered statutory return variance calculation. */
public interface TieredStatutoryReturnVarianceStep {
    String describe();

    double adjust(TieredStatutoryReturnVariance item, double value);
}
