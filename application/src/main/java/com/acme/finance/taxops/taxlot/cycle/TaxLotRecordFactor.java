package com.acme.finance.taxops.taxlot.cycle;

/** One step of the tax lot record calculation. */
public interface TaxLotRecordFactor {
    String describe();

    double adjust(TaxLotRecord item, double value);
}
