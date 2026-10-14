package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** One step of the capped standalone price window calculation. */
public interface CappedStandalonePriceWindowFactor {
    String describe();

    double adjust(CappedStandalonePriceWindow item, double value);
}
