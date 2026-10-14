package com.acme.finance.revrec.standaloneprice.preference;

/** One step of the standalone price preference calculation. */
public interface StandalonePricePreferenceFactor {
    String describe();

    double adjust(StandalonePricePreference item, double value);
}
