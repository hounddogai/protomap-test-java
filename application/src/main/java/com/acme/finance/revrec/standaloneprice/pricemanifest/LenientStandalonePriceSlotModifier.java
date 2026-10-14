package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** One step of the lenient standalone price slot calculation. */
public interface LenientStandalonePriceSlotModifier {
    String describe();

    double adjust(LenientStandalonePriceSlot item, double value);
}
