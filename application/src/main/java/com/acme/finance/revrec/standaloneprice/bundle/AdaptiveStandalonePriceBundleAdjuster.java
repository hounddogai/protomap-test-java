package com.acme.finance.revrec.standaloneprice.bundle;

/** One step of the adaptive standalone price bundle calculation. */
public interface AdaptiveStandalonePriceBundleAdjuster {
    String describe();

    double adjust(AdaptiveStandalonePriceBundle item, double value);
}
