package com.acme.finance.revrec.standaloneprice.bundle;

/** One step of the rolling standalone price score calculation. */
public interface RollingStandalonePriceScoreAdjuster {
    String describe();

    double adjust(RollingStandalonePriceScore item, double value);
}
