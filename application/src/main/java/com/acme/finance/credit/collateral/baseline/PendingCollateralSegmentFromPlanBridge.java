package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.credit.rating.window.RatingPlan;
import com.acme.finance.credit.rating.window.RatingPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCollateralSegmentFromPlanBridge {
    private PendingCollateralSegmentFromPlanBridge() {}

    public static Map<String, Double> summarizeRatingPlansForSegment(List<RatingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCollateralSegment> derivePendingCollateralSegmentsFromPlan(List<RatingPlan> items) {
        List<PendingCollateralSegment> out = new ArrayList<>();
        for (RatingPlan item : items) {
            PendingCollateralSegment derived = PendingCollateralSegments.newPendingCollateralSegment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePendingCollateralSegment(PendingCollateralSegment item) {
        return RatingPlanPolicies.normalizeRatingPlanCode(item.getCode());
    }
}
