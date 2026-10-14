package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.revrec.deferral.deferralestimate.AdaptiveDeferralEstimatePolicies;
import com.acme.finance.revrec.deferral.deferralestimate.DeferralAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPerformanceObligationCheckpointFromAssignmentBridge {
    private StrictPerformanceObligationCheckpointFromAssignmentBridge() {}

    public static Map<String, Double> summarizeDeferralAssignmentsForCheckpoint(List<DeferralAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPerformanceObligationCheckpoint> deriveStrictPerformanceObligationCheckpointsFromAssignment(List<DeferralAssignment> items) {
        List<StrictPerformanceObligationCheckpoint> out = new ArrayList<>();
        for (DeferralAssignment item : items) {
            StrictPerformanceObligationCheckpoint derived = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitStrictPerformanceObligationCheckpoint(StrictPerformanceObligationCheckpoint item) {
        return AdaptiveDeferralEstimatePolicies.classifyAdaptiveDeferralEstimate(item.projectedValue());
    }
}
