package com.acme.finance.taxops.taxlot.checkpoint;

/** One step of the tax lot mapping calculation. */
public interface TaxLotMappingFactor {
    String describe();

    double adjust(TaxLotMapping item, double value);
}
