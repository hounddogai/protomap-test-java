package com.acme.finance.revrec.standaloneprice.adjustment;

/** One step of the batched standalone price claim calculation. */
public interface BatchedStandalonePriceClaimAdjuster {
    String describe();

    double adjust(BatchedStandalonePriceClaim item, double value);
}
