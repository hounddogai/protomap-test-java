package com.acme.finance.taxops.filing.adjustment;

/** One step of the filing adjustment calculation. */
public interface FilingAdjustmentModifier {
    String describe();

    double adjust(FilingAdjustment item, double value);
}
