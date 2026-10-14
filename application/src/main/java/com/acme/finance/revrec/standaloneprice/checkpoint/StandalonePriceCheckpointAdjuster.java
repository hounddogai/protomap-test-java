package com.acme.finance.revrec.standaloneprice.checkpoint;

/** One step of the standalone price checkpoint calculation. */
public interface StandalonePriceCheckpointAdjuster {
    String describe();

    double adjust(StandalonePriceCheckpoint item, double value);
}
