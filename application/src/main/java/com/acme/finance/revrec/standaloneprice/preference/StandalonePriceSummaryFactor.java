package com.acme.finance.revrec.standaloneprice.preference;

/** One step of the standalone price summary calculation. */
public interface StandalonePriceSummaryFactor {
    String describe();

    double adjust(StandalonePriceSummary item, double value);
}
