package com.acme.finance.credit.rating.entry;

import com.acme.finance.credit.covenant.covenanttarget.WeightedCovenantBatch;
import com.acme.finance.credit.covenant.covenanttarget.WeightedCovenantBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingSegmentFromBatchBridge {
    private RatingSegmentFromBatchBridge() {}

    public static Map<String, Double> summarizeWeightedCovenantBatchesForSegment(List<WeightedCovenantBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedCovenantBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingSegment> deriveRatingSegmentsFromBatch(List<WeightedCovenantBatch> items) {
        List<RatingSegment> out = new ArrayList<>();
        for (WeightedCovenantBatch item : items) {
            RatingSegment derived = RatingSegments.newRatingSegment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeRatingSegment(RatingSegment item) {
        return WeightedCovenantBatchPolicies.weightedCovenantBatchWeight(6, true);
    }
}
