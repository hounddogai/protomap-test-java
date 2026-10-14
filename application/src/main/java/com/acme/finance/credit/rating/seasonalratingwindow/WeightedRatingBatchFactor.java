package com.acme.finance.credit.rating.seasonalratingwindow;

/** One step of the weighted rating batch calculation. */
public interface WeightedRatingBatchFactor {
    String describe();

    double adjust(WeightedRatingBatch item, double value);
}
