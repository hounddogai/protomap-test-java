package com.acme.finance.revrec.standaloneprice.window;

/** One step of the global standalone price slot calculation. */
public interface GlobalStandalonePriceSlotModifier {
    String describe();

    double adjust(GlobalStandalonePriceSlot item, double value);
}
