package com.acme.finance.taxops.taxlot.schedule;

/** One step of the tax lot schedule calculation. */
public interface TaxLotScheduleFactor {
    String describe();

    double adjust(TaxLotSchedule item, double value);
}
