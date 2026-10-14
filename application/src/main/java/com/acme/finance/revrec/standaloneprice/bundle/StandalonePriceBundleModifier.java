package com.acme.finance.revrec.standaloneprice.bundle;

/** One step of the standalone price bundle calculation. */
public interface StandalonePriceBundleModifier {
    String describe();

    double adjust(StandalonePriceBundle item, double value);
}
