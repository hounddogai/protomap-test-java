package com.acme.finance.taxops.taxlot.lotplan;

/** One step of the tax lot score calculation. */
public interface TaxLotScoreAdjuster {
    String describe();

    double adjust(TaxLotScore item, double value);
}
