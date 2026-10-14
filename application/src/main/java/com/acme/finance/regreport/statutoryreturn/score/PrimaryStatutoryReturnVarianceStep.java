package com.acme.finance.regreport.statutoryreturn.score;

/** One step of the primary statutory return variance calculation. */
public interface PrimaryStatutoryReturnVarianceStep {
    String describe();

    double adjust(PrimaryStatutoryReturnVariance item, double value);
}
