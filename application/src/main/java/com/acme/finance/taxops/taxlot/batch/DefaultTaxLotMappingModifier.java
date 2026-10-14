package com.acme.finance.taxops.taxlot.batch;

/** One step of the default tax lot mapping calculation. */
public interface DefaultTaxLotMappingModifier {
    String describe();

    double adjust(DefaultTaxLotMapping item, double value);
}
