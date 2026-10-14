package com.acme.finance.taxops.taxreturn.adjustment;

/** One step of the regional tax return adjustment calculation. */
public interface RegionalTaxReturnAdjustmentModifier {
    String describe();

    double adjust(RegionalTaxReturnAdjustment item, double value);
}
