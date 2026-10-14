package com.acme.finance.revrec.standaloneprice.adjustment;

/** One step of the standalone price adjustment calculation. */
public interface StandalonePriceAdjustmentModifier {
    String describe();

    double adjust(StandalonePriceAdjustment item, double value);
}
