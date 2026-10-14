package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.closeops.consolidation.segment.ConsolidationSegment;
import com.acme.finance.closeops.consolidation.segment.TieredConsolidationProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPeriodCloseEstimateFromSegmentBridge {
    private WeightedPeriodCloseEstimateFromSegmentBridge() {}

    public static Map<String, Double> summarizeConsolidationSegmentsForEstimate(List<ConsolidationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPeriodCloseEstimate> deriveWeightedPeriodCloseEstimatesFromSegment(List<ConsolidationSegment> items) {
        List<WeightedPeriodCloseEstimate> out = new ArrayList<>();
        for (ConsolidationSegment item : items) {
            WeightedPeriodCloseEstimate derived = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeWeightedPeriodCloseEstimate(WeightedPeriodCloseEstimate item) {
        return TieredConsolidationProposalPolicies.tieredConsolidationProposalBucket(item.effectiveLoad());
    }
}
