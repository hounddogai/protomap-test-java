package com.acme.finance.revrec.standaloneprice.quota;

/** One step of the standalone price tier calculation. */
public interface StandalonePriceTierFactor {
    String describe();

    double adjust(StandalonePriceTier item, double value);
}
