package com.acme.finance.taxops.taxreturn.returngroup;

/** One step of the tax return variance calculation. */
public interface TaxReturnVarianceStep {
    String describe();

    double adjust(TaxReturnVariance item, double value);
}
