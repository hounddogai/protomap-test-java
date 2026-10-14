package com.acme.finance.taxops.taxlot.batch;

/** One step of the tax lot rule calculation. */
public interface TaxLotRuleStep {
    String describe();

    double adjust(TaxLotRule item, double value);
}
