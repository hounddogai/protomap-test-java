package com.acme.finance.revrec.standaloneprice.metric;

/** One step of the standalone price request calculation. */
public interface StandalonePriceRequestFactor {
    String describe();

    double adjust(StandalonePriceRequest item, double value);
}
