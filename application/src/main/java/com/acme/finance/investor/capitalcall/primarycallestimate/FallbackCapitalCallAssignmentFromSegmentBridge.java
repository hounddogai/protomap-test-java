package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.investor.distribution.budget.DistributionSegment;
import com.acme.finance.investor.distribution.budget.SeasonalDistributionBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCapitalCallAssignmentFromSegmentBridge {
    private FallbackCapitalCallAssignmentFromSegmentBridge() {}

    public static Map<String, Double> summarizeDistributionSegmentsForAssignment(List<DistributionSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCapitalCallAssignment> deriveFallbackCapitalCallAssignmentsFromSegment(List<DistributionSegment> items) {
        List<FallbackCapitalCallAssignment> out = new ArrayList<>();
        for (DistributionSegment item : items) {
            FallbackCapitalCallAssignment derived = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyFallbackCapitalCallAssignment(FallbackCapitalCallAssignment item) {
        return SeasonalDistributionBudgetPolicies.normalizeSeasonalDistributionBudgetCode(item.getCode());
    }
}
