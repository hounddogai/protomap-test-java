package com.acme.finance.revrec.standaloneprice.score;

/** One step of the standalone price score calculation. */
public interface StandalonePriceScoreFactor {
    String describe();

    double adjust(StandalonePriceScore item, double value);
}
