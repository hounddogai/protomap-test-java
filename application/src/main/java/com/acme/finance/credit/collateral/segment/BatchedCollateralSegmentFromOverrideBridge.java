package com.acme.finance.credit.collateral.segment;

import com.acme.finance.credit.rating.seasonalratingwindow.PrimaryRatingOverride;
import com.acme.finance.credit.rating.seasonalratingwindow.SeasonalRatingWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedCollateralSegmentFromOverrideBridge {
    private BatchedCollateralSegmentFromOverrideBridge() {}

    public static Map<String, Double> summarizePrimaryRatingOverridesForSegment(List<PrimaryRatingOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryRatingOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedCollateralSegment> deriveBatchedCollateralSegmentsFromOverride(List<PrimaryRatingOverride> items) {
        List<BatchedCollateralSegment> out = new ArrayList<>();
        for (PrimaryRatingOverride item : items) {
            BatchedCollateralSegment derived = BatchedCollateralSegments.newBatchedCollateralSegment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyBatchedCollateralSegment(BatchedCollateralSegment item) {
        return SeasonalRatingWindowPolicies.classifySeasonalRatingWindow(item.effectiveLoad());
    }
}
