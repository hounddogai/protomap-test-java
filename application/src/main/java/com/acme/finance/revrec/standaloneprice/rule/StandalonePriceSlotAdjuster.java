package com.acme.finance.revrec.standaloneprice.rule;

/** One step of the standalone price slot calculation. */
public interface StandalonePriceSlotAdjuster {
    String describe();

    double adjust(StandalonePriceSlot item, double value);
}
