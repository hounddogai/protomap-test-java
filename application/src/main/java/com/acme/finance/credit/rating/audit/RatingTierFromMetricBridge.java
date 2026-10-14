package com.acme.finance.credit.rating.audit;

import com.acme.finance.credit.exposure.policy.AdaptiveExposureMetric;
import com.acme.finance.credit.exposure.policy.ManualExposurePolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingTierFromMetricBridge {
    private RatingTierFromMetricBridge() {}

    public static Map<String, Double> summarizeAdaptiveExposureMetricsForTier(List<AdaptiveExposureMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveExposureMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingTier> deriveRatingTiersFromMetric(List<AdaptiveExposureMetric> items) {
        List<RatingTier> out = new ArrayList<>();
        for (AdaptiveExposureMetric item : items) {
            RatingTier derived = RatingTiers.newRatingTier(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planRatingTier(RatingTier item) {
        return ManualExposurePolicyPolicies.manualExposurePolicyBucket(item.adjustedExposure());
    }
}
