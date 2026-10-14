package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.cashmgmt.sweep.allocation.SweepAllocation;
import com.acme.finance.cashmgmt.sweep.allocation.SweepAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepSummaryFromAllocationBridge {
    private SweepSummaryFromAllocationBridge() {}

    public static Map<String, Double> summarizeSweepAllocationsForSummary(List<SweepAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SweepSummary> deriveSweepSummariesFromAllocation(List<SweepAllocation> items) {
        List<SweepSummary> out = new ArrayList<>();
        for (SweepAllocation item : items) {
            SweepSummary derived = SweepSummaries.newSweepSummary(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeSweepSummary(SweepSummary item) {
        return SweepAllocationPolicies.sweepAllocationBucket(item.effectiveTotal());
    }
}
