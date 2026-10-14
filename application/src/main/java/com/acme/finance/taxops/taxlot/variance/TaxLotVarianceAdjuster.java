package com.acme.finance.taxops.taxlot.variance;

/** One step of the tax lot variance calculation. */
public interface TaxLotVarianceAdjuster {
    String describe();

    double adjust(TaxLotVariance item, double value);
}
