package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.closeops.periodclose.closerule.PeriodCloseThreshold;
import com.acme.finance.closeops.periodclose.closerule.PeriodCloseThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationSegmentFromThresholdBridge {
    private ConsolidationSegmentFromThresholdBridge() {}

    public static Map<String, Double> summarizePeriodCloseThresholdsForSegment(List<PeriodCloseThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationSegment> deriveConsolidationSegmentsFromThreshold(List<PeriodCloseThreshold> items) {
        List<ConsolidationSegment> out = new ArrayList<>();
        for (PeriodCloseThreshold item : items) {
            ConsolidationSegment derived = ConsolidationSegments.newConsolidationSegment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchConsolidationSegment(ConsolidationSegment item) {
        return PeriodCloseThresholdPolicies.periodCloseThresholdWeight(3, true);
    }
}
