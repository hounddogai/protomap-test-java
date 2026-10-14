package com.acme.finance.investor.distribution.budget;

import com.acme.finance.investor.capitalcall.variance.AdaptiveCapitalCallBudget;
import com.acme.finance.investor.capitalcall.variance.AdaptiveCapitalCallBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionSegmentFromBudgetBridge {
    private DistributionSegmentFromBudgetBridge() {}

    public static Map<String, Double> summarizeAdaptiveCapitalCallBudgetsForSegment(List<AdaptiveCapitalCallBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveCapitalCallBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionSegment> deriveDistributionSegmentsFromBudget(List<AdaptiveCapitalCallBudget> items) {
        List<DistributionSegment> out = new ArrayList<>();
        for (AdaptiveCapitalCallBudget item : items) {
            DistributionSegment derived = DistributionSegments.newDistributionSegment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateDistributionSegment(DistributionSegment item) {
        return AdaptiveCapitalCallBudgetPolicies.adaptiveCapitalCallBudgetWeight(4, true);
    }
}
