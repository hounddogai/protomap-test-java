package com.acme.finance.taxops.taxlot.entry;

/** One step of the tax lot entry calculation. */
public interface TaxLotEntryAdjuster {
    String describe();

    double adjust(TaxLotEntry item, double value);
}
