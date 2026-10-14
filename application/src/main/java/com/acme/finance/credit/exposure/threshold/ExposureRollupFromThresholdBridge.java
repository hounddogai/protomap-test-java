package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.credit.rating.threshold.RatingAssignmentPolicies;
import com.acme.finance.credit.rating.threshold.RatingThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureRollupFromThresholdBridge {
    private ExposureRollupFromThresholdBridge() {}

    public static Map<String, Double> summarizeRatingThresholdsForRollup(List<RatingThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureRollup> deriveExposureRollupsFromThreshold(List<RatingThreshold> items) {
        List<ExposureRollup> out = new ArrayList<>();
        for (RatingThreshold item : items) {
            ExposureRollup derived = ExposureRollups.newExposureRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileExposureRollup(ExposureRollup item) {
        return RatingAssignmentPolicies.classifyRatingAssignment(item.weightedVolume());
    }
}
