package com.acme.finance.taxops.taxlot.schedule;

/** One step of the lenient tax lot adjustment calculation. */
public interface LenientTaxLotAdjustmentAdjuster {
    String describe();

    double adjust(LenientTaxLotAdjustment item, double value);
}
