package com.acme.finance.revrec.standaloneprice.score;

/** One step of the primary standalone price score calculation. */
public interface PrimaryStandalonePriceScoreStep {
    String describe();

    double adjust(PrimaryStandalonePriceScore item, double value);
}
