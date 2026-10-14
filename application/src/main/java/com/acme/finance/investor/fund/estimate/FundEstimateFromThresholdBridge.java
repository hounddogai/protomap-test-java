package com.acme.finance.investor.fund.estimate;

import com.acme.finance.investor.capitalcall.callcycle.LenientCapitalCallThreshold;
import com.acme.finance.investor.capitalcall.callcycle.LenientCapitalCallThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundEstimateFromThresholdBridge {
    private FundEstimateFromThresholdBridge() {}

    public static Map<String, Double> summarizeLenientCapitalCallThresholdsForEstimate(List<LenientCapitalCallThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientCapitalCallThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FundEstimate> deriveFundEstimatesFromThreshold(List<LenientCapitalCallThreshold> items) {
        List<FundEstimate> out = new ArrayList<>();
        for (LenientCapitalCallThreshold item : items) {
            FundEstimate derived = FundEstimates.newFundEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeFundEstimate(FundEstimate item) {
        return LenientCapitalCallThresholdPolicies.lenientCapitalCallThresholdWeight(7, true);
    }
}
