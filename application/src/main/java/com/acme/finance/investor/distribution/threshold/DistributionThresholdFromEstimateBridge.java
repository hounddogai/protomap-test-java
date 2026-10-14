package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.investor.capitalcall.tier.CapitalCallEstimate;
import com.acme.finance.investor.capitalcall.tier.CapitalCallMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionThresholdFromEstimateBridge {
    private DistributionThresholdFromEstimateBridge() {}

    public static Map<String, Double> summarizeCapitalCallEstimatesForThreshold(List<CapitalCallEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionThreshold> deriveDistributionThresholdsFromEstimate(List<CapitalCallEstimate> items) {
        List<DistributionThreshold> out = new ArrayList<>();
        for (CapitalCallEstimate item : items) {
            DistributionThreshold derived = DistributionThresholds.newDistributionThreshold(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeDistributionThreshold(DistributionThreshold item) {
        return CapitalCallMappingPolicies.capitalCallMappingWeight(6, true);
    }
}
