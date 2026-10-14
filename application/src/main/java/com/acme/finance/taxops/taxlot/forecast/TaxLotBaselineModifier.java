package com.acme.finance.taxops.taxlot.forecast;

/** One step of the tax lot baseline calculation. */
public interface TaxLotBaselineModifier {
    String describe();

    double adjust(TaxLotBaseline item, double value);
}
