package com.acme.finance.revrec.standaloneprice.target;

/** One step of the standalone price milestone calculation. */
public interface StandalonePriceMilestoneFactor {
    String describe();

    double adjust(StandalonePriceMilestone item, double value);
}
