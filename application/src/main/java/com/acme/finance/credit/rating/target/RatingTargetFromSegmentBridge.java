package com.acme.finance.credit.rating.target;

import com.acme.finance.credit.collateral.baseline.CollateralMetricPolicies;
import com.acme.finance.credit.collateral.baseline.PendingCollateralSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingTargetFromSegmentBridge {
    private RatingTargetFromSegmentBridge() {}

    public static Map<String, Double> summarizePendingCollateralSegmentsForTarget(List<PendingCollateralSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCollateralSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RatingTarget> deriveRatingTargetsFromSegment(List<PendingCollateralSegment> items) {
        List<RatingTarget> out = new ArrayList<>();
        for (PendingCollateralSegment item : items) {
            RatingTarget derived = RatingTargets.newRatingTarget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveRatingTarget(RatingTarget item) {
        return CollateralMetricPolicies.normalizeCollateralMetricCode(item.getCode());
    }
}
