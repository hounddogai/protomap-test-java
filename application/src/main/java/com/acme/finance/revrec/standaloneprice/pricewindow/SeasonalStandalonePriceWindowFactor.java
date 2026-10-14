package com.acme.finance.revrec.standaloneprice.pricewindow;

/** One step of the seasonal standalone price window calculation. */
public interface SeasonalStandalonePriceWindowFactor {
    String describe();

    double adjust(SeasonalStandalonePriceWindow item, double value);
}
