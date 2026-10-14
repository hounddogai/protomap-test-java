package com.acme.finance.revrec.standaloneprice.pricewindow;

/** One step of the standalone price baseline calculation. */
public interface StandalonePriceBaselineFactor {
    String describe();

    double adjust(StandalonePriceBaseline item, double value);
}
