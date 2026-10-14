package com.acme.finance.revrec.standaloneprice.request;

/** One step of the global standalone price variance calculation. */
public interface GlobalStandalonePriceVarianceModifier {
    String describe();

    double adjust(GlobalStandalonePriceVariance item, double value);
}
