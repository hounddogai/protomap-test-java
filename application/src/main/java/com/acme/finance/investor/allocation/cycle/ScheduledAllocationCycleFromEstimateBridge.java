package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.investor.capitalcall.primarycallestimate.FallbackCapitalCallAssignmentPolicies;
import com.acme.finance.investor.capitalcall.primarycallestimate.RollingCapitalCallEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledAllocationCycleFromEstimateBridge {
    private ScheduledAllocationCycleFromEstimateBridge() {}

    public static Map<String, Double> summarizeRollingCapitalCallEstimatesForCycle(List<RollingCapitalCallEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingCapitalCallEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledAllocationCycle> deriveScheduledAllocationCyclesFromEstimate(List<RollingCapitalCallEstimate> items) {
        List<ScheduledAllocationCycle> out = new ArrayList<>();
        for (RollingCapitalCallEstimate item : items) {
            ScheduledAllocationCycle derived = ScheduledAllocationCycles.newScheduledAllocationCycle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyScheduledAllocationCycle(ScheduledAllocationCycle item) {
        return FallbackCapitalCallAssignmentPolicies.fallbackCapitalCallAssignmentBucket(item.measuredValue());
    }
}
