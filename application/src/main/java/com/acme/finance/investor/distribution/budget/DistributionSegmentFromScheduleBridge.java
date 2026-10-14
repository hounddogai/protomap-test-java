package com.acme.finance.investor.distribution.budget;

import com.acme.finance.investor.allocation.rule.AllocationSchedule;
import com.acme.finance.investor.allocation.rule.DefaultAllocationPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionSegmentFromScheduleBridge {
    private DistributionSegmentFromScheduleBridge() {}

    public static Map<String, Double> summarizeAllocationSchedulesForSegment(List<AllocationSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionSegment> deriveDistributionSegmentsFromSchedule(List<AllocationSchedule> items) {
        List<DistributionSegment> out = new ArrayList<>();
        for (AllocationSchedule item : items) {
            DistributionSegment derived = DistributionSegments.newDistributionSegment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleDistributionSegment(DistributionSegment item) {
        return DefaultAllocationPolicyPolicies.normalizeDefaultAllocationPolicyCode(item.getCode());
    }
}
