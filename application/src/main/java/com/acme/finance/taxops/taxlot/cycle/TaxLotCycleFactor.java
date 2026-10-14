package com.acme.finance.taxops.taxlot.cycle;

/** One step of the tax lot cycle calculation. */
public interface TaxLotCycleFactor {
    String describe();

    double adjust(TaxLotCycle item, double value);
}
