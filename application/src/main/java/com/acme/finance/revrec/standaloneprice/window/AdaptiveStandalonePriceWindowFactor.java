package com.acme.finance.revrec.standaloneprice.window;

/** One step of the adaptive standalone price window calculation. */
public interface AdaptiveStandalonePriceWindowFactor {
    String describe();

    double adjust(AdaptiveStandalonePriceWindow item, double value);
}
