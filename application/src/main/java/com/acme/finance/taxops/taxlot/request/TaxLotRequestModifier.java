package com.acme.finance.taxops.taxlot.request;

/** One step of the tax lot request calculation. */
public interface TaxLotRequestModifier {
    String describe();

    double adjust(TaxLotRequest item, double value);
}
