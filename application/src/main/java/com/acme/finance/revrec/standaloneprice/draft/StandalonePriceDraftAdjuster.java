package com.acme.finance.revrec.standaloneprice.draft;

/** One step of the standalone price draft calculation. */
public interface StandalonePriceDraftAdjuster {
    String describe();

    double adjust(StandalonePriceDraft item, double value);
}
