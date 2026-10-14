package com.acme.finance.revrec.standaloneprice.target;

/** One step of the standalone price group calculation. */
public interface StandalonePriceGroupModifier {
    String describe();

    double adjust(StandalonePriceGroup item, double value);
}
