package com.acme.finance.regreport.statutoryreturn.metric;

/** One step of the statutory return variance calculation. */
public interface StatutoryReturnVarianceAdjuster {
    String describe();

    double adjust(StatutoryReturnVariance item, double value);
}
