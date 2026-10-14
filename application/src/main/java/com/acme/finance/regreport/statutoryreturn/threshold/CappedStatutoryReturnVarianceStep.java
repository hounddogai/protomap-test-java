package com.acme.finance.regreport.statutoryreturn.threshold;

/** One step of the capped statutory return variance calculation. */
public interface CappedStatutoryReturnVarianceStep {
    String describe();

    double adjust(CappedStatutoryReturnVariance item, double value);
}
