package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.leasing.remeasurement.summary.CappedRemeasurementSummary;
import com.acme.finance.leasing.remeasurement.summary.PendingRemeasurementRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackRightOfUseSegmentFromSummaryBridge {
    private FallbackRightOfUseSegmentFromSummaryBridge() {}

    public static Map<String, Double> summarizeCappedRemeasurementSummariesForSegment(List<CappedRemeasurementSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRemeasurementSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackRightOfUseSegment> deriveFallbackRightOfUseSegmentsFromSummary(List<CappedRemeasurementSummary> items) {
        List<FallbackRightOfUseSegment> out = new ArrayList<>();
        for (CappedRemeasurementSummary item : items) {
            FallbackRightOfUseSegment derived = FallbackRightOfUseSegments.newFallbackRightOfUseSegment(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyFallbackRightOfUseSegment(FallbackRightOfUseSegment item) {
        return PendingRemeasurementRollupPolicies.pendingRemeasurementRollupBucket(item.projectedValue());
    }
}
