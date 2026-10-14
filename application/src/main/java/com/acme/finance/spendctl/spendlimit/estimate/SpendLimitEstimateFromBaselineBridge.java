package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.spendctl.spendlimit.profile.SpendLimitBaseline;
import com.acme.finance.spendctl.spendlimit.profile.SpendLimitProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitEstimateFromBaselineBridge {
    private SpendLimitEstimateFromBaselineBridge() {}

    public static Map<String, Double> summarizeSpendLimitBaselinesForEstimate(List<SpendLimitBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitEstimate> deriveSpendLimitEstimatesFromBaseline(List<SpendLimitBaseline> items) {
        List<SpendLimitEstimate> out = new ArrayList<>();
        for (SpendLimitBaseline item : items) {
            SpendLimitEstimate derived = SpendLimitEstimates.newSpendLimitEstimate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applySpendLimitEstimate(SpendLimitEstimate item) {
        return SpendLimitProfilePolicies.spendLimitProfileWeight(7, true);
    }
}
