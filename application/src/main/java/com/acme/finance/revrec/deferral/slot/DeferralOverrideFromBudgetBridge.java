package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.revrec.performanceobligation.segment.PerformanceObligationBudget;
import com.acme.finance.revrec.performanceobligation.segment.PerformanceObligationSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralOverrideFromBudgetBridge {
    private DeferralOverrideFromBudgetBridge() {}

    public static Map<String, Double> summarizePerformanceObligationBudgetsForOverride(List<PerformanceObligationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralOverride> deriveDeferralOverridesFromBudget(List<PerformanceObligationBudget> items) {
        List<DeferralOverride> out = new ArrayList<>();
        for (PerformanceObligationBudget item : items) {
            DeferralOverride derived = DeferralOverrides.newDeferralOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyDeferralOverride(DeferralOverride item) {
        return PerformanceObligationSegmentPolicies.performanceObligationSegmentBucket(item.projectedLoad());
    }
}
