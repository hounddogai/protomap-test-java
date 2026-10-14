package com.acme.finance.revrec.standaloneprice.pricewindow;

/** One step of the strict standalone price variance calculation. */
public interface StrictStandalonePriceVarianceAdjuster {
    String describe();

    double adjust(StrictStandalonePriceVariance item, double value);
}
