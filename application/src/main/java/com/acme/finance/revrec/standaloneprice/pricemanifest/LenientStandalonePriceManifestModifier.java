package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** One step of the lenient standalone price manifest calculation. */
public interface LenientStandalonePriceManifestModifier {
    String describe();

    double adjust(LenientStandalonePriceManifest item, double value);
}
