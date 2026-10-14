package com.acme.finance.revrec.standaloneprice.estimate;

/** One step of the standalone price template calculation. */
public interface StandalonePriceTemplateModifier {
    String describe();

    double adjust(StandalonePriceTemplate item, double value);
}
