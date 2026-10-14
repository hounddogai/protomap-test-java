package com.acme.finance.revrec.standaloneprice.pricetarget;

/** One step of the pending standalone price metric calculation. */
public interface PendingStandalonePriceMetricAdjuster {
    String describe();

    double adjust(PendingStandalonePriceMetric item, double value);
}
