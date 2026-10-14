package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.closeops.periodclose.closerule.CappedPeriodCloseRule;
import com.acme.finance.closeops.periodclose.closerule.CappedPeriodCloseRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPeriodCloseEstimateFromRuleBridge {
    private WeightedPeriodCloseEstimateFromRuleBridge() {}

    public static Map<String, Double> summarizeCappedPeriodCloseRulesForEstimate(List<CappedPeriodCloseRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedPeriodCloseRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPeriodCloseEstimate> deriveWeightedPeriodCloseEstimatesFromRule(List<CappedPeriodCloseRule> items) {
        List<WeightedPeriodCloseEstimate> out = new ArrayList<>();
        for (CappedPeriodCloseRule item : items) {
            WeightedPeriodCloseEstimate derived = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveWeightedPeriodCloseEstimate(WeightedPeriodCloseEstimate item) {
        return CappedPeriodCloseRulePolicies.cappedPeriodCloseRuleBucket(item.effectiveLoad());
    }
}
