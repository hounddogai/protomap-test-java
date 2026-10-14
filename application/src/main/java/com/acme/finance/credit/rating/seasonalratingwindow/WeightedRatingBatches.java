package com.acme.finance.credit.rating.seasonalratingwindow;

public final class WeightedRatingBatches {
    private WeightedRatingBatches() {}

    /** Starts a weighted rating batch in status idle. */
    public static WeightedRatingBatch newWeightedRatingBatch(String code, String name) {
        return new WeightedRatingBatch(code, name, "", "", 0, "", 0, "", 0.0, 0.0, WeightedRatingBatchStatus.IDLE);
    }
}
