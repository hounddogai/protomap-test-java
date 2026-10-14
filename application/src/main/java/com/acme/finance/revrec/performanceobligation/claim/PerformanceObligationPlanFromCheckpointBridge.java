package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.revrec.deferral.summary.DeferralCheckpoint;
import com.acme.finance.revrec.deferral.summary.DeferralCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationPlanFromCheckpointBridge {
    private PerformanceObligationPlanFromCheckpointBridge() {}

    public static Map<String, Double> summarizeDeferralCheckpointsForPlan(List<DeferralCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationPlan> derivePerformanceObligationPlansFromCheckpoint(List<DeferralCheckpoint> items) {
        List<PerformanceObligationPlan> out = new ArrayList<>();
        for (DeferralCheckpoint item : items) {
            PerformanceObligationPlan derived = PerformanceObligationPlans.newPerformanceObligationPlan(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectPerformanceObligationPlan(PerformanceObligationPlan item) {
        return DeferralCheckpointPolicies.deferralCheckpointBucket(item.effectiveLoad());
    }
}
