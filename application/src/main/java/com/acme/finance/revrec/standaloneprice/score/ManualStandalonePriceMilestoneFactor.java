package com.acme.finance.revrec.standaloneprice.score;

/** One step of the manual standalone price milestone calculation. */
public interface ManualStandalonePriceMilestoneFactor {
    String describe();

    double adjust(ManualStandalonePriceMilestone item, double value);
}
