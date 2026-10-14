package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.investor.nav.checkpoint.NavCheckpoint;
import com.acme.finance.investor.nav.checkpoint.NavWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationEstimateFromCheckpointBridge {
    private AllocationEstimateFromCheckpointBridge() {}

    public static Map<String, Double> summarizeNavCheckpointsForEstimate(List<NavCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationEstimate> deriveAllocationEstimatesFromCheckpoint(List<NavCheckpoint> items) {
        List<AllocationEstimate> out = new ArrayList<>();
        for (NavCheckpoint item : items) {
            AllocationEstimate derived = AllocationEstimates.newAllocationEstimate(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeAllocationEstimate(AllocationEstimate item) {
        return NavWindowPolicies.navWindowWeight(8, true);
    }
}
