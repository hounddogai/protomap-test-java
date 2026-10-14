package com.acme.finance.taxops.taxlot.rollup;

/** One step of the tax lot rollup calculation. */
public interface TaxLotRollupAdjuster {
    String describe();

    double adjust(TaxLotRollup item, double value);
}
