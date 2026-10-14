package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.cashmgmt.pool.rollup.PoolThreshold;
import com.acme.finance.cashmgmt.pool.rollup.PoolThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastReviewFromThresholdBridge {
    private ForecastReviewFromThresholdBridge() {}

    public static Map<String, Double> summarizePoolThresholdsForReview(List<PoolThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastReview> deriveForecastReviewsFromThreshold(List<PoolThreshold> items) {
        List<ForecastReview> out = new ArrayList<>();
        for (PoolThreshold item : items) {
            ForecastReview derived = ForecastReviews.newForecastReview(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeForecastReview(ForecastReview item) {
        return PoolThresholdPolicies.poolThresholdBucket(item.projectedVolume());
    }
}
