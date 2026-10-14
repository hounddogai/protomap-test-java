package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.List;

/** A rule a weighted rating batch must pass. Check returns its problems, or none. */
public interface WeightedRatingBatchRule {
    List<String> check(WeightedRatingBatch item);
}
